package com.healthcare.common.exception;

import org.springframework.http.HttpStatus;

/**
 * Thrown when the authenticated user lacks permission for the requested action.
 */
public class ForbiddenException extends BusinessException {

    public ForbiddenException(String message) {
        super(message, HttpStatus.FORBIDDEN, "FORBIDDEN");
    }
}
