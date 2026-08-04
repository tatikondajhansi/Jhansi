package com.healthcare.review.repository;

import com.healthcare.review.domain.Review;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface ReviewRepository extends JpaRepository<Review, UUID> {
    Page<Review> findByDoctorId(UUID doctorId, Pageable p);
    @Query("SELECT AVG(r.rating) FROM Review r WHERE r.doctorId = :doctorId")
    Double avgRatingByDoctorId(UUID doctorId);
}
