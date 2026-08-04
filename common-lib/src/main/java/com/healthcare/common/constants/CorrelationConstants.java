package com.healthcare.common.constants;

/**
 * HTTP header and MDC key used for distributed tracing correlation IDs.
 */
public final class CorrelationConstants {

    public static final String CORRELATION_ID_HEADER = "X-Correlation-Id";
    public static final String CORRELATION_ID_MDC_KEY = "correlationId";

    private CorrelationConstants() {
        throw new UnsupportedOperationException("Utility class");
    }
}
