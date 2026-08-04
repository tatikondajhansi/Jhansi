package com.healthcare.appointment.service;

import com.healthcare.common.constants.KafkaTopics;
import com.healthcare.common.event.*;
import com.healthcare.common.exception.*;
import com.healthcare.common.security.AuthContext;
import com.healthcare.appointment.client.DoctorClient;
import com.healthcare.appointment.domain.Appointment;
import com.healthcare.appointment.repository.AppointmentRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.*;
import org.slf4j.MDC;
import org.springframework.data.domain.*;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.UUID;

@Service @RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository repo;
    private final KafkaTemplate<String, Object> kafka;
    private final DoctorClient doctorClient;

    @Transactional @CircuitBreaker(name = "doctorService")
    public AppointmentResponse create(CreateRequest req) {
        if (!AuthContext.hasRole("PATIENT") && !AuthContext.hasRole("ADMIN"))
            throw new BusinessException("Patients only", org.springframework.http.HttpStatus.FORBIDDEN);
        doctorClient.getDoctor(req.doctorId());
        Appointment a = Appointment.builder().patientId(req.patientId()).doctorId(req.doctorId())
                .appointmentDateTime(req.appointmentDateTime()).reason(req.reason()).status(Appointment.Status.SCHEDULED).build();
        a = repo.save(a);
        kafka.send(KafkaTopics.APPOINTMENT_CREATED, AppointmentCreatedEvent.builder()
                .appointmentId(a.getId()).patientId(a.getPatientId()).doctorId(a.getDoctorId())
                .appointmentDateTime(a.getAppointmentDateTime()).status(a.getStatus().name())
                .correlationId(MDC.get("correlationId")).source("appointment-service").build());
        return toResponse(a);
    }

    @Transactional(readOnly = true) public AppointmentResponse get(UUID id) {
        return toResponse(repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Appointment", id)));
    }

    @Transactional(readOnly = true) public Page<AppointmentResponse> byPatient(UUID patientId, Pageable p) {
        return repo.findByPatientId(patientId, p).map(this::toResponse);
    }

    @Transactional public AppointmentResponse cancel(UUID id, String reason) {
        Appointment a = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Appointment", id));
        a.setStatus(Appointment.Status.CANCELLED);
        a.setCancellationReason(reason);
        a = repo.save(a);
        kafka.send(KafkaTopics.APPOINTMENT_CANCELLED, AppointmentCancelledEvent.builder()
                .appointmentId(a.getId()).patientId(a.getPatientId()).doctorId(a.getDoctorId())
                .cancellationReason(reason).source("appointment-service").build());
        return toResponse(a);
    }

    private AppointmentResponse toResponse(Appointment a) {
        return new AppointmentResponse(a.getId(), a.getPatientId(), a.getDoctorId(), a.getAppointmentDateTime(), a.getStatus().name(), a.getReason());
    }

    public record CreateRequest(UUID patientId, UUID doctorId, LocalDateTime appointmentDateTime, String reason) {}
    public record AppointmentResponse(UUID id, UUID patientId, UUID doctorId, LocalDateTime appointmentDateTime, String status, String reason) {}
}
