package com.moaresoliveira.couponapi.application.coupon.usecase.create;

import com.moaresoliveira.couponapi.domain.coupon.entity.Coupon;
import com.moaresoliveira.couponapi.domain.coupon.enums.CouponStatus;
import com.moaresoliveira.couponapi.domain.coupon.exception.InvalidExpirationDateException;
import com.moaresoliveira.couponapi.domain.coupon.repository.CouponRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreateCouponServiceTest {

    @Mock
    private CouponRepository couponRepository;

    @InjectMocks
    private CreateCouponService createCouponService;

    @Test
    @DisplayName("Deve criar um cupom com sucesso quando o comando for válido")
    void shouldCreateCouponSuccessfully() {
       
        CreateCouponCommand command = new CreateCouponCommand(
                "ABC123",
                "Desconto de 20% para novos usuários",
                BigDecimal.valueOf(20.0),
                LocalDateTime.now().plusDays(5),
                false
        );

        Coupon savedCoupon = Coupon.builder().status(CouponStatus.ACTIVE).build();
        when(couponRepository.save(any(Coupon.class))).thenReturn(savedCoupon);

       
        Coupon result = createCouponService.execute(command);

       
        assertThat(result).isNotNull();
        verify(couponRepository, times(1)).save(any(Coupon.class));
    }

    @Test
    @DisplayName("Deve repassar a exceção caso a data de expiração seja inválida")
    void shouldPropagateExceptionWhenExpirationDateIsInvalid() {
       
        CreateCouponCommand command = new CreateCouponCommand(
                "ABC123",
                "Desconto de 20%",
                BigDecimal.valueOf(20.0),
                LocalDateTime.now().minusDays(1),
                false
        );

       
        assertThatThrownBy(() -> createCouponService.execute(command))
                .isInstanceOf(InvalidExpirationDateException.class);

        verify(couponRepository, never()).save(any());
    }
}
