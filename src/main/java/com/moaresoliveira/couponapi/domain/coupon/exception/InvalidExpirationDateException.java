package com.moaresoliveira.couponapi.domain.coupon.exception;

public class InvalidExpirationDateException extends CouponException {
    public InvalidExpirationDateException() {
        super("Expiration Date should not be before the creation date");
    }
}
