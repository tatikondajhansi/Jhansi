package com.healthcare.notification.integration;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j @Service
public class SendGridEmailService {
    @Value("${sendgrid.from-email:noreply@healthcare.com}") private String fromEmail;

    public void sendEmail(String to, String subject, String body) {
        log.info("SendGrid email from={} to={} subject={}", fromEmail, to, subject);
        // Production: Mail mail = new Mail(from, subject, to, new Content("text/plain", body));
    }
}
