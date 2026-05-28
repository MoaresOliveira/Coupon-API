package com.moaresoliveira.couponapi.presentation.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class CreateCouponRequest {

    @NotBlank
    @Schema(
            example = "ABC123",
            description = "Coupon code"
    )
    private String code;

    @NotBlank
    @Size(max = 500)
    @ToString.Exclude
    @Schema(
            example = "10% OFF para novos usuários",
            description = "Coupon description"
    )
    private String description;

    @NotNull
    @DecimalMin("0.5")
    @Schema(
            example = "15.50",
            description = "Discount value"
    )
    private BigDecimal discountValue;

    @NotNull
    @Future
    @Schema(
            example = "2026-12-31T23:59:59",
            description = "Expiration date"
    )
    private LocalDateTime expirationDate;

    @Schema(
            example = "false",
            description = "Coupon published status"
    )
    private boolean published;
}
