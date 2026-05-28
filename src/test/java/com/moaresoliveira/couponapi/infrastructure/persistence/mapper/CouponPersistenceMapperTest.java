package com.moaresoliveira.couponapi.infrastructure.persistence.mapper;

import com.moaresoliveira.couponapi.domain.coupon.entity.Coupon;
import com.moaresoliveira.couponapi.domain.coupon.enums.CouponStatus;
import com.moaresoliveira.couponapi.domain.coupon.valueobject.CouponCode;
import com.moaresoliveira.couponapi.domain.coupon.valueobject.DiscountValue;
import com.moaresoliveira.couponapi.infrastructure.persistence.entity.CouponEntity;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class CouponPersistenceMapperTest {

    private final CouponPersistenceMapper mapper = new CouponPersistenceMapperImpl();

    @Test
    @DisplayName("Deve mapear CouponEntity para Coupon")
    void shouldMapEntityToDomain() {

       
        CouponEntity entity = new CouponEntity();

        entity.setId(UUID.randomUUID());
        entity.setCode("XYZ999");
        entity.setDescription("20% OFF");
        entity.setDiscountValue(BigDecimal.valueOf(20.0));
        entity.setExpirationDate(LocalDateTime.now().plusDays(5));
        entity.setPublished(true);
        entity.setDeleted(false);
        entity.setStatus(CouponStatus.ACTIVE);

       
        Coupon result = mapper.toDomain(entity);

       
        assertThat(result).isNotNull();
        assertThat(result.getCode().getValue()).isEqualTo("XYZ999");
        assertThat(result.getDescription()).isEqualTo("20% OFF");
        assertThat(result.getDiscountValue().getValue()).isEqualTo(BigDecimal.valueOf(20.0));
        assertThat(result.isPublished()).isTrue();
        assertThat(result.isDeleted()).isFalse();
        assertThat(result.getStatus()).isEqualTo(CouponStatus.ACTIVE);
    }

    @Test
    @DisplayName("Deve mapear Coupon para CouponEntity")
    void shouldMapDomainToEntity() {

       
        Coupon coupon = Coupon.builder()
                .id(UUID.randomUUID())
                .code(new CouponCode("AAA111"))
                .description("30% OFF")
                .discountValue(new DiscountValue(BigDecimal.valueOf(30.0)))
                .expirationDate(LocalDateTime.now().plusDays(30))
                .published(true)
                .status(CouponStatus.ACTIVE)
                .createdAt(LocalDateTime.now())
                .build();

       
        CouponEntity result = mapper.fromDomain(coupon);

       
        assertThat(result).isNotNull();
        assertThat(result.getCode()).isEqualTo("AAA111");
        assertThat(result.getDescription()).isEqualTo("30% OFF");
        assertThat(result.getDiscountValue()).isEqualTo(BigDecimal.valueOf(30.0));
        assertThat(result.isPublished()).isTrue();
    }
}
