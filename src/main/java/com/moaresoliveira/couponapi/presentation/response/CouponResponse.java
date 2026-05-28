package com.moaresoliveira.couponapi.presentation.response;

import com.moaresoliveira.couponapi.domain.coupon.enums.CouponStatus;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class CouponResponse {
    private UUID id;
    private String code;
    private String description;
    private BigDecimal discountValue;
    private LocalDateTime expirationDate;
    private CouponStatus status;

    private boolean published;
    private boolean redeemed;
}
