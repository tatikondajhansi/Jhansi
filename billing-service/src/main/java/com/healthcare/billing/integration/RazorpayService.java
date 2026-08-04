package com.healthcare.billing.integration;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.UUID;

/** Razorpay payment gateway integration (stub for dev; wire real SDK in production). */
@Slf4j @Service
public class RazorpayService {
    @Value("${razorpay.key-id:demo}") private String keyId;
    @Value("${razorpay.key-secret:demo}") private String keySecret;

    public String createOrder(BigDecimal amount, UUID paymentId) {
        log.info("Razorpay order created keyId={} amount={} paymentId={}", keyId, amount, paymentId);
        return "order_" + paymentId.toString().substring(0, 8);
    }

    public boolean verifyPayment(String orderId, String paymentId, String signature) {
        log.info("Verifying Razorpay payment orderId={}", orderId);
        return paymentId != null && !paymentId.isBlank();
    }
}
