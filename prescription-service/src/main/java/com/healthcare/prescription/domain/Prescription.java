package com.healthcare.prescription.domain;

import com.healthcare.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import java.util.*;

@Entity @Table(name = "prescriptions")
@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class Prescription extends BaseEntity {
    @Column(name = "appointment_id") private UUID appointmentId;
    @Column(name = "doctor_id") private UUID doctorId;
    @Column(name = "patient_id") private UUID patientId;
    private String diagnosis;
    @JdbcTypeCode(SqlTypes.JSON) @Column(columnDefinition = "jsonb")
    @Builder.Default private List<Map<String, String>> medications = new ArrayList<>();
    @Column(name = "file_url") private String fileUrl;
    @Column(name = "ai_summary") private String aiSummary;
}
