package com.healthcare.billing.domain;

import com.healthcare.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity @Table(name = "payments")
@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class Payment extends BaseEntity {
    @Column(name = "appointment_id") private UUID appointmentId;
    @Column(name = "patient_id") private UUID patientId;
    private BigDecimal amount;
    @Builder.Default private String currency = "INR";
    @Enumerated(EnumType.STRING) @Builder.Default private Status status = Status.PENDING;
    @Column(name = "transaction_id") private String transactionId;
    @Column(name = "payment_gateway") @Builder.Default private String paymentGateway = "RAZORPAY";
    public enum Status { PENDING, SUCCESS, FAILED, REFUNDED }
}
