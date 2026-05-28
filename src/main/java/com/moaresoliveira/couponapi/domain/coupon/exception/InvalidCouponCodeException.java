package com.moaresoliveira.couponapi.domain.coupon.exception;

public class InvalidCouponCodeException extends CouponException {
    public InvalidCouponCodeException() {
        super("Coupon code must contain 6 characters (letters and numbers only)");
    }
}
