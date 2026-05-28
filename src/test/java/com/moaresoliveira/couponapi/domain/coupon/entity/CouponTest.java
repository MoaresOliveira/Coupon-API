package com.moaresoliveira.couponapi.domain.coupon.entity;

import com.moaresoliveira.couponapi.domain.coupon.enums.CouponStatus;
import com.moaresoliveira.couponapi.domain.coupon.exception.CouponAlreadyDeletedException;
import com.moaresoliveira.couponapi.domain.coupon.exception.InvalidDescriptionException;
import com.moaresoliveira.couponapi.domain.coupon.exception.InvalidExpirationDateException;
import com.moaresoliveira.couponapi.domain.coupon.valueobject.CouponCode;
import com.moaresoliveira.couponapi.domain.coupon.valueobject.DiscountValue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.assertj.core.api.Assertions.*;

class CouponTest {

    private Coupon coupon;

    @BeforeEach
    void setUp() {
        coupon = Coupon.builder().status(CouponStatus.ACTIVE).build();
    }

    @Nested
    @DisplayName("Testes do Construtor")
    class ConstructorTests {
        @Test
        @DisplayName("Deve inicializar o cupom com o estado padrão correto")
        void shouldInitializeWithDefaultValues() {
            assertThat(coupon.getStatus()).isEqualTo(CouponStatus.ACTIVE);
            assertThat(coupon.isPublished()).isFalse();
            assertThat(coupon.isDeleted()).isFalse();
            assertThat(coupon.isRedeemed()).isFalse();
        }
    }

    @Nested
    @DisplayName("Testes do método delete()")
    class DeleteTests {
        @Test
        @DisplayName("Deve deletar o cupom com sucesso quando não estiver deletado")
        void shouldDeleteCouponSuccessfully() {
            coupon.delete();

            assertThat(coupon.isDeleted()).isTrue();
            assertThat(coupon.getStatus()).isEqualTo(CouponStatus.DELETED);
            assertThat(coupon.getDeletedAt()).isBeforeOrEqualTo(LocalDateTime.now());
        }

        @Test
        @DisplayName("Deve lançar exceção ao tentar deletar um cupom já deletado")
        void shouldThrowExceptionWhenAlreadyDeleted() {
            coupon.delete();

            assertThatThrownBy(() -> coupon.delete())
                    .isInstanceOf(CouponAlreadyDeletedException.class);
        }
    }

    @Nested
    @DisplayName("Testes do método validateConstraints()")
    class ValidateConstraintsTests {

        @Test
        @DisplayName("Deve validar com sucesso quando os dados forem válidos")
        void shouldValidateSuccessfully() {
            assertThatCode(() -> Coupon.create(
                    new CouponCode("ABC123"),
                    "Cupom válido de 10% de desconto",
                    new DiscountValue(BigDecimal.TEN),
                    LocalDateTime.now().plusDays(1),
                    false
            )).doesNotThrowAnyException();
        }

        @Test
        @DisplayName("Deve lançar exceção se a data de expiração for nula")
        void shouldThrowExceptionWhenExpirationDateIsNull() {
            CouponCode code = new CouponCode("ABC123");
            DiscountValue discount = new DiscountValue(BigDecimal.TEN);
            assertThatThrownBy(() -> Coupon.create(code, "Descrição válida", discount, null, false))
                    .isInstanceOf(InvalidExpirationDateException.class);
        }

        @Test
        @DisplayName("Deve lançar exceção se a data de expiração for anterior à criação")
        void shouldThrowExceptionWhenExpirationDateIsBeforeCreatedAt() {
            CouponCode code = new CouponCode("ABC123");
            DiscountValue discount = new DiscountValue(BigDecimal.TEN);
            LocalDateTime pastDate = LocalDateTime.now().minusDays(1);

            assertThatThrownBy(() -> Coupon.create(code, "Descrição válida", discount, pastDate, false))
                    .isInstanceOf(InvalidExpirationDateException.class);
        }

        @Test
        @DisplayName("Deve lançar exceção se a descrição for nula")
        void shouldThrowExceptionWhenDescriptionIsNull() {
            CouponCode code = new CouponCode("ABC123");
            DiscountValue discount = new DiscountValue(BigDecimal.TEN);
            LocalDateTime expirationDate = LocalDateTime.now().plusDays(1);
            assertThatThrownBy(() -> Coupon.create(code, null, discount, expirationDate, false))
                    .isInstanceOf(InvalidDescriptionException.class);
        }

        @Test
        @DisplayName("Deve lançar exceção se a descrição for vazia")
        void shouldThrowExceptionWhenDescriptionIsEmpty() {
            CouponCode code = new CouponCode("ABC123");
            DiscountValue discount = new DiscountValue(BigDecimal.TEN);
            LocalDateTime expirationDate = LocalDateTime.now().plusDays(1);
            assertThatThrownBy(() -> Coupon.create(code, "", discount, expirationDate, false))
                    .isInstanceOf(InvalidDescriptionException.class);
        }

        @Test
        @DisplayName("Deve lançar exceção se a descrição tiver mais de 500 caracteres")
        void shouldThrowExceptionWhenDescriptionIsTooLong() {
            CouponCode code = new CouponCode("ABC123");
            DiscountValue discount = new DiscountValue(BigDecimal.TEN);
            LocalDateTime expiration = LocalDateTime.now().plusDays(1);
            String description = "a".repeat(501);
            assertThatThrownBy(() -> Coupon.create(code, description, discount, expiration, false))
                    .isInstanceOf(InvalidDescriptionException.class);
        }
    }

    @Nested
    @DisplayName("Testes do método refreshStatus()")
    class RefreshStatusTests {

        @Test
        @DisplayName("Deve manter o status DELETED se o cupom estiver marcado como deletado")
        void shouldKeepDeletedStatusIfDeleted() {
            coupon.delete();

            coupon.refreshStatus();

            assertThat(coupon.getStatus()).isEqualTo(CouponStatus.DELETED);
        }

        @Test
        @DisplayName("Deve alterar o status para INACTIVE se estiver expirado")
        void shouldSetInactiveWhenExpired() {
            Coupon expired = Coupon.builder()
                    .expirationDate(LocalDateTime.now().minusSeconds(1))
                    .status(CouponStatus.ACTIVE)
                    .build();

            expired.refreshStatus();

            assertThat(expired.getStatus()).isEqualTo(CouponStatus.INACTIVE);
        }

        @Test
        @DisplayName("Deve alterar o status para INACTIVE se a data de expiração for nula")
        void shouldSetInactiveWhenExpirationDateIsNull() {
            Coupon expired = Coupon.builder()
                    .expirationDate(null)
                    .status(CouponStatus.ACTIVE)
                    .build();

            expired.refreshStatus();

            assertThat(expired.getStatus()).isEqualTo(CouponStatus.INACTIVE);
        }

        @Test
        @DisplayName("Deve manter ou alterar para ACTIVE se não estiver deletado nem expirado")
        void shouldSetActiveWhenNotDeletedAndNotExpired() {
            Coupon active = Coupon.builder()
                    .expirationDate(LocalDateTime.now().plusDays(1))
                    .status(CouponStatus.INACTIVE)
                    .build();

            active.refreshStatus();

            assertThat(active.getStatus()).isEqualTo(CouponStatus.ACTIVE);
        }
    }

    @Nested
    @DisplayName("Testes de Getters e Setters (Garantia de 100% de cobertura)")
    class GettersAndSettersTests {
        @Test
        @DisplayName("Deve atribuir e recuperar os valores de todas as propriedades")
        void testGettersAndSetters() {
            UUID id = UUID.randomUUID();
            CouponCode code = new CouponCode("PROM10");
            DiscountValue discount = new DiscountValue(new BigDecimal("10.0"));
            LocalDateTime now = LocalDateTime.now();
            LocalDateTime expiration = now.plusDays(10);
            LocalDateTime deletedAt = now.minusDays(1);

            Coupon c = Coupon.builder()
                    .id(id)
                    .code(code)
                    .description("Descrição")
                    .discountValue(discount)
                    .expirationDate(expiration)
                    .published(true)
                    .deleted(true)
                    .redeemed(true)
                    .status(CouponStatus.DELETED)
                    .createdAt(now)
                    .deletedAt(deletedAt)
                    .build();

            assertThat(c.getId()).isEqualTo(id);
            assertThat(c.getCode()).isEqualTo(code);
            assertThat(c.getDiscountValue()).isEqualTo(discount);
            assertThat(c.isPublished()).isTrue();
            assertThat(c.isRedeemed()).isTrue();
            assertThat(c.getDeletedAt()).isEqualTo(deletedAt);
            assertThat(c.getCreatedAt()).isEqualTo(now);
            assertThat(c.getExpirationDate()).isEqualTo(expiration);

            c.setPublished(false);
            c.setRedeemed(false);
            assertThat(c.isPublished()).isFalse();
            assertThat(c.isRedeemed()).isFalse();
        }
    }
}
