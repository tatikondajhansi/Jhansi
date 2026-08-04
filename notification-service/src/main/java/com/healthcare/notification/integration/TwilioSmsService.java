package com.healthcare.notification.integration;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j @Service
public class TwilioSmsService {
    @Value("${twilio.account-sid:demo}") private String accountSid;
    @Value("${twilio.phone-number:+10000000000}") private String from;

    public void sendSms(String to, String body) {
        log.info("Twilio SMS from={} to={} body={}", from, to, body);
        // Production: Twilio.init(accountSid, authToken); Message.creator(...)
    }
}
