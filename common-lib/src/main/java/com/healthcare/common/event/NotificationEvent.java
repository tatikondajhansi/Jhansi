package com.healthcare.common.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.Map;
import java.util.UUID;

/**
 * Generic notification event consumed by the notification service.
 */
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class NotificationEvent extends BaseEvent {

    private UUID recipientId;
    private String recipientEmail;
    private String recipientPhone;
    private NotificationChannel channel;
    private String subject;
    private String body;
    private Map<String, String> metadata;

    public enum NotificationChannel {
        EMAIL, SMS, PUSH
    }
}
