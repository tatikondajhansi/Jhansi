package com.healthcare.doctor.dto;

import com.healthcare.doctor.domain.Doctor;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface DoctorMapper {
    DoctorDto.Response toResponse(Doctor d);
    @Mapping(target = "rating", ignore = true)
    @Mapping(target = "active", constant = "true")
    Doctor toEntity(DoctorDto.CreateRequest r);
}
