package com.healthcare.doctor.domain;

import com.healthcare.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import java.time.DayOfWeek;
import java.time.LocalTime;

@Entity
@Table(name = "doctor_availability")
@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class DoctorAvailability extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "doctor_id") private Doctor doctor;
    @Enumerated(EnumType.STRING) private DayOfWeek dayOfWeek;
    @Column(name = "start_time") private LocalTime startTime;
    @Column(name = "end_time") private LocalTime endTime;
}
