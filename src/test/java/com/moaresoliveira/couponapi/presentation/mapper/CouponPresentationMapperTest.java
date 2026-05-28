package com.moaresoliveira.couponapi.presentation.mapper;

import com.moaresoliveira.couponapi.application.coupon.usecase.create.CreateCouponCommand;
import com.moaresoliveira.couponapi.domain.coupon.entity.Coupon;
import com.moaresoliveira.couponapi.domain.coupon.enums.CouponStatus;
import com.moaresoliveira.couponapi.domain.coupon.valueobject.CouponCode;
import com.moaresoliveira.couponapi.domain.coupon.valueobject.DiscountValue;
import com.moaresoliveira.couponapi.presentation.request.CreateCouponRequest;
import com.moaresoliveira.couponapi.presentation.response.CouponResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class CouponPresentationMapperTest {

    private final CouponPresentationMapper mapper = new CouponPresentationMapperImpl();

    @Test
    @DisplayName("Deve mapear CreateCouponRequest para CreateCouponCommand")
    void shouldMapRequestToCommand() {

       
        CreateCouponRequest request = new CreateCouponRequest();
        request.setCode("ABC123");
        request.setDescription("10% OFF");
        request.setDiscountValue(BigDecimal.valueOf(10.0));
        LocalDateTime expiration = LocalDateTime.now().plusDays(10);
        request.setExpirationDate(expiration);
        request.setPublished(true);

       
        CreateCouponCommand result = mapper.toCommand(request);

       
        assertThat(result).isNotNull();
        assertThat(result.code()).isEqualTo("ABC123");
        assertThat(result.description()).isEqualTo("10% OFF");
        assertThat(result.discountValue()).isEqualTo(BigDecimal.valueOf(10.0));
        assertThat(result.expirationDate()).isEqualTo(expiration);
        assertThat(result.published()).isTrue();
    }

    @Test
    @DisplayName("Deve mapear Coupon para CouponResponse")
    void shouldMapDomainToResponse() {

       
        UUID id = UUID.randomUUID();
        Coupon coupon = Coupon.builder()
                .id(id)
                .code(new CouponCode("BBB222"))
                .description("50% OFF")
                .discountValue(new DiscountValue(BigDecimal.valueOf(50.0)))
                .published(true)
                .status(CouponStatus.ACTIVE)
                .build();

       
        CouponResponse result = mapper.toResponse(coupon);

       
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(id);
        assertThat(result.getCode()).isEqualTo("BBB222");
        assertThat(result.getDescription()).isEqualTo("50% OFF");
        assertThat(result.getDiscountValue()).isEqualTo(BigDecimal.valueOf(50.0));
        assertThat(result.isPublished()).isTrue();
        assertThat(result.isRedeemed()).isFalse();
    }
}
