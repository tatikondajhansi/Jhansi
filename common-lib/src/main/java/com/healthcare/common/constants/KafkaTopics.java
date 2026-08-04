package com.healthcare.common.constants;

/**
 * Central registry of Kafka topic names used for asynchronous inter-service communication.
 */
public final class KafkaTopics {

    public static final String APPOINTMENT_CREATED = "appointment-created";
    public static final String APPOINTMENT_CANCELLED = "appointment-cancelled";
    public static final String PAYMENT_SUCCESS = "payment-success";
    public static final String PAYMENT_FAILED = "payment-failed";
    public static final String NOTIFICATION = "notification-topic";
    public static final String PRESCRIPTION_CREATED = "prescription-created";

    private KafkaTopics() {
        throw new UnsupportedOperationException("Utility class");
    }
}
