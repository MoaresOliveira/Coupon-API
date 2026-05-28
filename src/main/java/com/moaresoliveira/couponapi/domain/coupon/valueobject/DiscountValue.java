package com.moaresoliveira.couponapi.domain.coupon.valueobject;

import com.moaresoliveira.couponapi.domain.coupon.exception.InvalidDiscountValueException;
import lombok.ToString;

import java.math.BigDecimal;

@ToString(of = "value")
public class DiscountValue {

    private final BigDecimal value;

    public DiscountValue(BigDecimal value) {
        if(value == null || value.compareTo(BigDecimal.valueOf(0.5)) < 0) {
            throw new InvalidDiscountValueException();
        }

        this.value = value;
    }

    public BigDecimal getValue() {
        return value;
    }
}
