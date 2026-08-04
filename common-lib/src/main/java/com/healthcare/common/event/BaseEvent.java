package com.healthcare.common.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.util.UUID;

/**
 * Base class for all Kafka domain events providing common metadata fields.
 */
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public abstract class BaseEvent {

    @lombok.Builder.Default
    private String eventId = UUID.randomUUID().toString();

    @lombok.Builder.Default
    private Instant timestamp = Instant.now();

    private String correlationId;
    private String source;
}
