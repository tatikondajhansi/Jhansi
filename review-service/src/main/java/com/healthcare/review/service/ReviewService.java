package com.healthcare.review.service;

import com.healthcare.common.exception.*;
import com.healthcare.common.security.AuthContext;
import com.healthcare.review.domain.Review;
import com.healthcare.review.repository.ReviewRepository;
import lombok.*;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service @RequiredArgsConstructor
public class ReviewService {
    private final ReviewRepository repo;

    @Transactional
    public ReviewResponse create(CreateRequest req) {
        if (!AuthContext.hasRole("PATIENT")) throw new BusinessException("Patients only", HttpStatus.FORBIDDEN);
        Review r = Review.builder().doctorId(req.doctorId()).patientId(req.patientId())
                .appointmentId(req.appointmentId()).rating(req.rating()).comment(req.comment()).build();
        return toResponse(repo.save(r));
    }

    @Transactional(readOnly = true) public Page<ReviewResponse> byDoctor(UUID doctorId, Pageable p) {
        return repo.findByDoctorId(doctorId, p).map(this::toResponse);
    }

    @Transactional(readOnly = true) public Double avgRating(UUID doctorId) {
        return repo.avgRatingByDoctorId(doctorId);
    }

    private ReviewResponse toResponse(Review r) {
        return new ReviewResponse(r.getId(), r.getDoctorId(), r.getPatientId(), r.getRating(), r.getComment());
    }

    public record CreateRequest(UUID doctorId, UUID patientId, UUID appointmentId, int rating, String comment) {}
    public record ReviewResponse(UUID id, UUID doctorId, UUID patientId, int rating, String comment) {}
}
