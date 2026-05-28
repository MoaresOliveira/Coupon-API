package com.moaresoliveira.couponapi.presentation.response;

import java.time.LocalDateTime;

public record ErrorResponse(
        LocalDateTime timestamp,
        String reason,
        String error,
        String message
) {
}
