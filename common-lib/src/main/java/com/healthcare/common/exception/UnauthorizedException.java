package com.healthcare.common.exception;

import org.springframework.http.HttpStatus;

/**
 * Thrown when an operation violates authorization rules.
 */
public class UnauthorizedException extends BusinessException {

    public UnauthorizedException(String message) {
        super(message, HttpStatus.UNAUTHORIZED, "UNAUTHORIZED");
    }
}
