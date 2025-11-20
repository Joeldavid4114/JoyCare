package com.modus.JoyCare.repository;

import com.modus.JoyCare.model.Rating;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RatingRepository extends JpaRepository<Rating,Long> {
    List<Rating> findByServiceId(Long serviceId);

    Double getAverageRating(Long serviceId);
}
