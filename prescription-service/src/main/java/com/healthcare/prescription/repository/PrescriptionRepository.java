package com.healthcare.prescription.repository;

import com.healthcare.prescription.domain.Prescription;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface PrescriptionRepository extends JpaRepository<Prescription, UUID> {
    Page<Prescription> findByPatientId(UUID patientId, Pageable p);
}
