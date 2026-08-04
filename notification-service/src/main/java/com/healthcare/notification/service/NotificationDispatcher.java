package com.healthcare.notification.service;

import com.healthcare.common.event.*;
import com.healthcare.notification.integration.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j @Service @RequiredArgsConstructor
public class NotificationDispatcher {
    private final TwilioSmsService sms;
    private final SendGridEmailService email;

    public void dispatch(NotificationEvent event) {
        switch (event.getChannel()) {
            case SMS -> sms.sendSms(event.getRecipientPhone(), event.getBody());
            case EMAIL -> email.sendEmail(event.getRecipientEmail(), event.getSubject(), event.getBody());
            default -> log.warn("Unsupported channel: {}", event.getChannel());
        }
    }

    public void onAppointmentCreated(AppointmentCreatedEvent e) {
        email.sendEmail("patient@healthcare.com", "Appointment Confirmed",
                "Appointment " + e.getAppointmentId() + " scheduled for " + e.getAppointmentDateTime());
    }

    public void onPaymentSuccess(PaymentSuccessEvent e) {
        email.sendEmail("patient@healthcare.com", "Payment Received",
                "Payment of " + e.getAmount() + " " + e.getCurrency() + " successful.");
    }
}
