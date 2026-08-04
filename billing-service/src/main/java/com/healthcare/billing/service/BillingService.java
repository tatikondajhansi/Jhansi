package com.healthcare.billing.service;

import com.healthcare.common.constants.KafkaTopics;
import com.healthcare.common.event.*;
import com.healthcare.common.exception.ResourceNotFoundException;
import com.healthcare.billing.domain.Payment;
import com.healthcare.billing.integration.RazorpayService;
import com.healthcare.billing.repository.PaymentRepository;
import lombok.*;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.UUID;

@Service @RequiredArgsConstructor
public class BillingService {
    private final PaymentRepository repo;
    private final RazorpayService razorpay;
    private final KafkaTemplate<String, Object> kafka;

    @Transactional public PaymentResponse initiate(PaymentRequest req) {
        Payment p = Payment.builder().appointmentId(req.appointmentId()).patientId(req.patientId())
                .amount(req.amount()).status(Payment.Status.PENDING).build();
        p = repo.save(p);
        String orderId = razorpay.createOrder(req.amount(), p.getId());
        return new PaymentResponse(p.getId(), orderId, p.getStatus().name(), p.getAmount());
    }

    @Transactional public PaymentResponse confirm(UUID id, String txnId, String signature) {
        Payment p = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Payment", id));
        if (razorpay.verifyPayment(txnId, txnId, signature)) {
            p.setStatus(Payment.Status.SUCCESS);
            p.setTransactionId(txnId);
            repo.save(p);
            kafka.send(KafkaTopics.PAYMENT_SUCCESS, PaymentSuccessEvent.builder()
                    .paymentId(p.getId()).appointmentId(p.getAppointmentId()).patientId(p.getPatientId())
                    .amount(p.getAmount()).currency(p.getCurrency()).transactionId(txnId).source("billing-service").build());
        } else {
            p.setStatus(Payment.Status.FAILED);
            repo.save(p);
            kafka.send(KafkaTopics.PAYMENT_FAILED, PaymentFailedEvent.builder()
                    .paymentId(p.getId()).appointmentId(p.getAppointmentId()).patientId(p.getPatientId())
                    .amount(p.getAmount()).failureReason("Verification failed").source("billing-service").build());
        }
        return new PaymentResponse(p.getId(), txnId, p.getStatus().name(), p.getAmount());
    }

    @Transactional(readOnly = true) public PaymentResponse get(UUID id) {
        Payment p = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Payment", id));
        return new PaymentResponse(p.getId(), p.getTransactionId(), p.getStatus().name(), p.getAmount());
    }

    public record PaymentRequest(UUID appointmentId, UUID patientId, BigDecimal amount) {}
    public record PaymentResponse(UUID id, String transactionId, String status, BigDecimal amount) {}
}
