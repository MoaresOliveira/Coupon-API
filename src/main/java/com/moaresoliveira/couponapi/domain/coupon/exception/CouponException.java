package com.moaresoliveira.couponapi.domain.coupon.exception;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class CouponException extends RuntimeException {

    public CouponException(String message) {
        super(message);
    }
}
