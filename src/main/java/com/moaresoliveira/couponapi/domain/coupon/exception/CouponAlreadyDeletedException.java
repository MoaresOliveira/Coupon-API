package com.moaresoliveira.couponapi.domain.coupon.exception;

public class CouponAlreadyDeletedException extends CouponException {
    public CouponAlreadyDeletedException() {
        super("Coupon is already deleted");
    }
}
