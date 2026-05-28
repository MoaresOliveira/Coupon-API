package com.moaresoliveira.couponapi.presentation.swagger;

import com.moaresoliveira.couponapi.presentation.response.CouponResponse;
import com.moaresoliveira.couponapi.presentation.response.ErrorResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Operation(summary = "Create coupon", description = "Creates a new coupon")
@ApiResponses(value = {

        @ApiResponse(
                responseCode = "200",
                description = "Coupon created successfully",
                content = @Content(
                        schema = @Schema(implementation = CouponResponse.class),
                        examples = @ExampleObject(
                                value = """
                                        {
                                          "code": "ABC123",
                                          "description": "10% OFF para novos usuários",
                                          "discountValue": 15.5,
                                          "expirationDate": "2026-12-31T23:59:59",
                                          "id": "dd583647-8ae0-4b95-8805-18554e66552b",
                                          "published": false,
                                          "redeemed": false,
                                          "status": "ACTIVE"
                                        }
                                        """
                        )
                )
        ),
        @ApiResponse(
                responseCode = "400",
                description = "Invalid request",
                content = @Content(
                        schema = @Schema(implementation = ErrorResponse.class),
                        examples = @ExampleObject(
                                value = """
                                        {
                                          "timestamp": "2026-05-27T17:26:03",
                                          "reason": "Bad Request",
                                          "error": "InvalidCouponCodeException",
                                          "message": "Coupon code must contain 6 characters (letters and numbers only)"
                                        }
                                        """
                        )
                )
        )
})
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface CreateCoupon {
}
