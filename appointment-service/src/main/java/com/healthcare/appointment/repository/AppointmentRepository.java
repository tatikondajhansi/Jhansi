package com.healthcare.appointment.repository;

import com.healthcare.appointment.domain.Appointment;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface AppointmentRepository extends JpaRepository<Appointment, UUID> {
    Page<Appointment> findByPatientId(UUID patientId, Pageable p);
    Page<Appointment> findByDoctorId(UUID doctorId, Pageable p);
}
