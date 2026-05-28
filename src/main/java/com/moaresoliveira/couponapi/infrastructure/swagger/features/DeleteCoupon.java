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

@Operation(summary = "Delete Coupon",
        description = "Deletes a coupon by ID")
@ApiResponses(value = {

        @ApiResponse(
                responseCode = "204",
                description = "Coupon deleted successfully"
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
public @interface DeleteCoupon {
}
