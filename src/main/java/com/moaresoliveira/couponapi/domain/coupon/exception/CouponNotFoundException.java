package com.moaresoliveira.couponapi.domain.coupon.exception;

public class CouponNotFoundException extends CouponException {
    public CouponNotFoundException() {
        super("Coupon not found with provided id");
    }
}
