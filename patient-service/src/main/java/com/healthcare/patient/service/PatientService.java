package com.healthcare.patient.service;

import com.healthcare.common.exception.BusinessException;
import com.healthcare.common.exception.ResourceNotFoundException;
import com.healthcare.patient.config.CacheConfig;
import com.healthcare.patient.domain.MedicalRecord;
import com.healthcare.patient.domain.Patient;
import com.healthcare.patient.dto.CreateMedicalRecordRequest;
import com.healthcare.patient.dto.CreatePatientRequest;
import com.healthcare.patient.dto.MedicalRecordResponse;
import com.healthcare.patient.dto.PatientMapper;
import com.healthcare.patient.dto.PatientResponse;
import com.healthcare.patient.dto.UpdatePatientRequest;
import com.healthcare.patient.repository.MedicalRecordRepository;
import com.healthcare.patient.repository.PatientRepository;
import com.healthcare.patient.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;
    private final MedicalRecordRepository medicalRecordRepository;
    private final PatientMapper patientMapper;
    private final SecurityUtils securityUtils;

    @Transactional
    public PatientResponse createPatient(CreatePatientRequest request) {
        if (!securityUtils.isAdmin()) {
            throw new BusinessException("Only admins can create patient profiles", HttpStatus.FORBIDDEN);
        }
        if (patientRepository.existsByUserId(request.getUserId())) {
            throw new BusinessException("Patient profile already exists for user", HttpStatus.CONFLICT);
        }

        Patient patient = patientMapper.toEntity(request);
        patient = patientRepository.save(patient);
        log.info("Created patient profile id={} for userId={}", patient.getId(), patient.getUserId());
        return patientMapper.toResponse(patient);
    }

    @Cacheable(value = CacheConfig.PATIENT_CACHE, key = "#id")
    @Transactional(readOnly = true)
    public PatientResponse getPatientById(UUID id) {
        Patient patient = findPatientOrThrow(id);
        securityUtils.assertOwnerOrStaff(patient.getUserId());
        return patientMapper.toResponse(patient);
    }

    @Transactional(readOnly = true)
    public PatientResponse getPatientByUserId(UUID userId) {
        securityUtils.assertOwnerOrStaff(userId);
        Patient patient = patientRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient", userId));
        return patientMapper.toResponse(patient);
    }

    @Transactional(readOnly = true)
    public Page<PatientResponse> listPatients(Pageable pageable) {
        if (!securityUtils.isAdmin() && !securityUtils.isDoctor()) {
            throw new BusinessException("Only staff can list all patients", HttpStatus.FORBIDDEN);
        }
        return patientRepository.findAll(pageable).map(patientMapper::toResponse);
    }

    @CacheEvict(value = CacheConfig.PATIENT_CACHE, key = "#id")
    @Transactional
    public PatientResponse updatePatient(UUID id, UpdatePatientRequest request) {
        Patient patient = findPatientOrThrow(id);
        securityUtils.assertOwnerOrStaff(patient.getUserId());

        if (request.getDateOfBirth() != null) patient.setDateOfBirth(request.getDateOfBirth());
        if (request.getBloodGroup() != null) patient.setBloodGroup(request.getBloodGroup());
        if (request.getAddress() != null) patient.setAddress(request.getAddress());
        if (request.getEmergencyContact() != null) patient.setEmergencyContact(request.getEmergencyContact());
        if (request.getEmergencyPhone() != null) patient.setEmergencyPhone(request.getEmergencyPhone());
        if (request.getCity() != null) patient.setCity(request.getCity());
        if (request.getState() != null) patient.setState(request.getState());
        if (request.getPostalCode() != null) patient.setPostalCode(request.getPostalCode());

        patient = patientRepository.save(patient);
        log.info("Updated patient profile id={}", id);
        return patientMapper.toResponse(patient);
    }

    @CacheEvict(value = CacheConfig.PATIENT_CACHE, key = "#id")
    @Transactional
    public void deletePatient(UUID id) {
        if (!securityUtils.isAdmin()) {
            throw new BusinessException("Only admins can delete patient profiles", HttpStatus.FORBIDDEN);
        }
        Patient patient = findPatientOrThrow(id);
        patientRepository.delete(patient);
        log.info("Deleted patient profile id={}", id);
    }

    @Transactional
    public MedicalRecordResponse addMedicalRecord(UUID patientId, CreateMedicalRecordRequest request) {
        Patient patient = findPatientOrThrow(patientId);
        if (!securityUtils.isDoctor() && !securityUtils.isAdmin()) {
            securityUtils.assertOwnerOrStaff(patient.getUserId());
        }

        MedicalRecord record = MedicalRecord.builder()
                .patient(patient)
                .recordType(request.getRecordType())
                .title(request.getTitle())
                .description(request.getDescription())
                .recordedDate(request.getRecordedDate())
                .recordedBy(request.getRecordedBy())
                .build();

        record = medicalRecordRepository.save(record);
        log.info("Added medical record id={} for patientId={}", record.getId(), patientId);
        return patientMapper.toRecordResponse(record);
    }

    @Transactional(readOnly = true)
    public Page<MedicalRecordResponse> getMedicalHistory(UUID patientId, Pageable pageable) {
        Patient patient = findPatientOrThrow(patientId);
        securityUtils.assertOwnerOrStaff(patient.getUserId());
        return medicalRecordRepository.findByPatientId(patientId, pageable)
                .map(patientMapper::toRecordResponse);
    }

    private Patient findPatientOrThrow(UUID id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient", id));
    }
}
