package com.moaresoliveira.couponapi.domain.coupon.exception;

public class InvalidDescriptionException extends CouponException {
    public InvalidDescriptionException() {
        super("Description length must be greater than 0 and equal or less than 500 characters");
    }
}
