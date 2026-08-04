package com.healthcare.doctor.repository;

import com.healthcare.doctor.domain.Doctor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface DoctorRepository extends JpaRepository<Doctor, UUID> {
    Optional<Doctor> findByUserId(UUID userId);
    Page<Doctor> findBySpecializationContainingIgnoreCase(String spec, Pageable pageable);
    Page<Doctor> findByCityIgnoreCase(String city, Pageable pageable);
}
