package com.healthcare.prescription.service;

import com.healthcare.common.constants.KafkaTopics;
import com.healthcare.common.event.PrescriptionCreatedEvent;
import com.healthcare.common.exception.ResourceNotFoundException;
import com.healthcare.common.security.AuthContext;
import com.healthcare.prescription.domain.Prescription;
import com.healthcare.prescription.integration.*;
import com.healthcare.prescription.repository.PrescriptionRepository;
import lombok.*;
import org.springframework.data.domain.*;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import java.util.*;

@Service @RequiredArgsConstructor
public class PrescriptionService {
    private final PrescriptionRepository repo;
    private final S3StorageService s3;
    private final OpenAiSummaryService openAi;
    private final KafkaTemplate<String, Object> kafka;

    @Transactional
    public PrescriptionResponse create(CreateRequest req, MultipartFile file) {
        if (!AuthContext.hasRole("DOCTOR") && !AuthContext.hasRole("ADMIN"))
            throw new com.healthcare.common.exception.ForbiddenException("Doctors only");
        Prescription p = Prescription.builder().appointmentId(req.appointmentId()).doctorId(req.doctorId())
                .patientId(req.patientId()).diagnosis(req.diagnosis()).medications(req.medications()).build();
        p = repo.save(p);
        if (file != null && !file.isEmpty()) p.setFileUrl(s3.upload(p.getId(), file));
        p.setAiSummary(openAi.generateSummary(req.diagnosis(), req.medications().toString()));
        p = repo.save(p);
        kafka.send(KafkaTopics.PRESCRIPTION_CREATED, PrescriptionCreatedEvent.builder()
                .prescriptionId(p.getId()).patientId(p.getPatientId()).doctorId(p.getDoctorId())
                .appointmentId(p.getAppointmentId()).fileUrl(p.getFileUrl()).source("prescription-service").build());
        return toResponse(p);
    }

    @Transactional(readOnly = true) public PrescriptionResponse get(UUID id) {
        return toResponse(repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Prescription", id)));
    }

    @Transactional(readOnly = true) public Page<PrescriptionResponse> byPatient(UUID patientId, Pageable pg) {
        AuthContext.assertOwnerOrStaff(patientId);
        return repo.findByPatientId(patientId, pg).map(this::toResponse);
    }

    private PrescriptionResponse toResponse(Prescription p) {
        return new PrescriptionResponse(p.getId(), p.getPatientId(), p.getDoctorId(), p.getAppointmentId(),
                p.getDiagnosis(), p.getMedications(), p.getFileUrl(), p.getAiSummary());
    }

    public record CreateRequest(UUID appointmentId, UUID doctorId, UUID patientId, String diagnosis,
                                List<Map<String, String>> medications) {}
    public record PrescriptionResponse(UUID id, UUID patientId, UUID doctorId, UUID appointmentId,
                                       String diagnosis, List<Map<String,String>> medications, String fileUrl, String aiSummary) {}
}
