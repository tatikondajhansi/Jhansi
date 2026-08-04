package com.healthcare.doctor.service;

import com.healthcare.common.exception.*;
import com.healthcare.common.security.AuthContext;
import com.healthcare.doctor.domain.*;
import com.healthcare.doctor.dto.*;
import com.healthcare.doctor.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service @RequiredArgsConstructor
public class DoctorService {
    private final DoctorRepository doctorRepo;
    private final DoctorAvailabilityRepository availRepo;
    private final DoctorMapper mapper;

    @Transactional public DoctorDto.Response create(DoctorDto.CreateRequest req) {
        if (!AuthContext.hasRole("ADMIN")) throw new BusinessException("Admin only", HttpStatus.FORBIDDEN);
        Doctor d = mapper.toEntity(req);
        return mapper.toResponse(doctorRepo.save(d));
    }

    @Cacheable("doctors") @Transactional(readOnly = true)
    public DoctorDto.Response getById(UUID id) {
        return mapper.toResponse(doctorRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Doctor", id)));
    }

    @Transactional(readOnly = true)
    public Page<DoctorDto.Response> list(String specialization, String city, Pageable p) {
        if (specialization != null) return doctorRepo.findBySpecializationContainingIgnoreCase(specialization, p).map(mapper::toResponse);
        if (city != null) return doctorRepo.findByCityIgnoreCase(city, p).map(mapper::toResponse);
        return doctorRepo.findAll(p).map(mapper::toResponse);
    }

    @Transactional public DoctorDto.Response update(UUID id, DoctorDto.UpdateRequest req) {
        Doctor d = doctorRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Doctor", id));
        if (!AuthContext.hasRole("ADMIN") && !d.getUserId().equals(AuthContext.currentUserId()))
            throw new ForbiddenException("Access denied");
        if (req.getSpecialization() != null) d.setSpecialization(req.getSpecialization());
        if (req.getConsultationFee() != null) d.setConsultationFee(req.getConsultationFee());
        if (req.getBio() != null) d.setBio(req.getBio());
        if (req.getCity() != null) d.setCity(req.getCity());
        if (req.getState() != null) d.setState(req.getState());
        if (req.getLatitude() != null) d.setLatitude(req.getLatitude());
        if (req.getLongitude() != null) d.setLongitude(req.getLongitude());
        return mapper.toResponse(doctorRepo.save(d));
    }

    @Transactional public void setAvailability(UUID doctorId, DoctorDto.AvailabilityRequest req) {
        Doctor d = doctorRepo.findById(doctorId).orElseThrow(() -> new ResourceNotFoundException("Doctor", doctorId));
        if (!AuthContext.hasRole("ADMIN") && !d.getUserId().equals(AuthContext.currentUserId()))
            throw new ForbiddenException("Access denied");
        availRepo.save(DoctorAvailability.builder().doctor(d).dayOfWeek(req.getDayOfWeek())
                .startTime(req.getStartTime()).endTime(req.getEndTime()).build());
    }
}
