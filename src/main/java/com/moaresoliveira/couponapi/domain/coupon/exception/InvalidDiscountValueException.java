package com.moaresoliveira.couponapi.domain.coupon.exception;

public class InvalidDiscountValueException extends CouponException {
    public InvalidDiscountValueException() {
        super("Discount value must be at least 0.5");
    }
}
