package com.moaresoliveira.couponapi.domain.coupon.valueobject;

import com.moaresoliveira.couponapi.domain.coupon.exception.InvalidCouponCodeException;
import lombok.ToString;

@ToString(of = "value")
public class CouponCode {

    private final String value;

    public CouponCode(String value) {
        if (value == null) {
            throw new InvalidCouponCodeException();
        }

        String sanitized = value
                .replaceAll("[^a-zA-Z0-9]", "")
                .toUpperCase();

        if(sanitized.length() != 6) {
            throw new InvalidCouponCodeException();
        }

        this.value = sanitized;
    }

    public String getValue() {
        return value;
    }
}
