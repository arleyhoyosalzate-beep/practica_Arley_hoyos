package com.acme.challenge.exception;

import java.time.Instant;

public record ApiError(
        String message,
        Instant timestamp
) {
}
