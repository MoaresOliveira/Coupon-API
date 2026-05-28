package com.moaresoliveira.couponapi.application.coupon.usecase.create;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CreateCouponCommand(
        String code,
        String description,
        BigDecimal discountValue,
        LocalDateTime expirationDate,
        boolean published
) {}
