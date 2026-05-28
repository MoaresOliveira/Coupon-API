package com.moaresoliveira.couponapi.infrastructure.swagger.features;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Operation(summary = "Get Coupon",
        description = "Retrieves a coupon by ID")
@ApiResponses(value = {

        @ApiResponse(
                responseCode = "200",
                description = "Coupon retrieved successfully",
                content = @Content(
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
                description = "Inexistent Coupon",
                content = @Content(
                        examples = @ExampleObject(
                                value = """
                                        {
                                          "timestamp": "2026-05-27T17:39:47.3567848",
                                          "reason": "Bad Request",
                                          "error": "CouponNotFoundException",
                                          "message": "Coupon not found with provided id"
                                        }
                                        """
                        )
                )
        )
})
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface GetCoupon {
}
