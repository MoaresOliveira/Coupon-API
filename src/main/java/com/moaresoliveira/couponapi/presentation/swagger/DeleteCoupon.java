package com.moaresoliveira.couponapi.presentation.swagger;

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

@Operation(summary = "Delete Coupon", description = "Deletes a coupon by ID")
@ApiResponses(value = {

        @ApiResponse(
                responseCode = "204",
                description = "Coupon deleted successfully"
        ),
        @ApiResponse(
                responseCode = "400",
                description = "Coupon is already deleted",
                content = @Content(
                        schema = @Schema(implementation = ErrorResponse.class),
                        examples = @ExampleObject(
                                value = """
                                        {
                                          "timestamp": "2026-05-28T18:08:34.454222497",
                                          "reason": "Bad Request",
                                          "error": "CouponAlreadyDeletedException",
                                          "message": "Coupon is already deleted"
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
