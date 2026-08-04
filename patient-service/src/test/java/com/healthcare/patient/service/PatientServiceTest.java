package com.healthcare.patient.service;

import com.healthcare.common.exception.BusinessException;
import com.healthcare.patient.domain.Patient;
import com.healthcare.patient.dto.CreatePatientRequest;
import com.healthcare.patient.dto.PatientMapper;
import com.healthcare.patient.repository.PatientRepository;
import com.healthcare.patient.security.SecurityUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PatientServiceTest {

    @Mock private PatientRepository patientRepository;
    @Mock private com.healthcare.patient.repository.MedicalRecordRepository medicalRecordRepository;
    @Mock private PatientMapper patientMapper;
    @Mock private SecurityUtils securityUtils;

    @InjectMocks
    private PatientService patientService;

    @Test
    void createPatientShouldRequireAdminRole() {
        CreatePatientRequest request = CreatePatientRequest.builder()
                .userId(UUID.randomUUID())
                .build();

        when(securityUtils.isAdmin()).thenReturn(false);

        assertThatThrownBy(() -> patientService.createPatient(request))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("Only admins can create");
    }

    @Test
    void createPatientShouldRejectDuplicateUserId() {
        UUID userId = UUID.randomUUID();
        CreatePatientRequest request = CreatePatientRequest.builder().userId(userId).build();

        when(securityUtils.isAdmin()).thenReturn(true);
        when(patientRepository.existsByUserId(userId)).thenReturn(true);

        assertThatThrownBy(() -> patientService.createPatient(request))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("already exists");
    }
}
