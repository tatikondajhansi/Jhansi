package com.healthcare.notification.consumer;

import com.healthcare.common.constants.KafkaTopics;
import com.healthcare.common.event.*;
import com.healthcare.notification.service.NotificationDispatcher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j @Component @RequiredArgsConstructor
public class NotificationConsumer {
    private final NotificationDispatcher dispatcher;

    @KafkaListener(topics = KafkaTopics.NOTIFICATION, groupId = "notification-service")
    public void onNotification(NotificationEvent event) { dispatcher.dispatch(event); }

    @KafkaListener(topics = KafkaTopics.APPOINTMENT_CREATED, groupId = "notification-service")
    public void onAppointmentCreated(AppointmentCreatedEvent event) { dispatcher.onAppointmentCreated(event); }

    @KafkaListener(topics = KafkaTopics.PAYMENT_SUCCESS, groupId = "notification-service")
    public void onPaymentSuccess(PaymentSuccessEvent event) { dispatcher.onPaymentSuccess(event); }

    @KafkaListener(topics = KafkaTopics.PRESCRIPTION_CREATED, groupId = "notification-service")
    public void onPrescription(PrescriptionCreatedEvent event) {
        log.info("Prescription notification for patient={}", event.getPatientId());
    }
}
