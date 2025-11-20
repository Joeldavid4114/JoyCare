package com.modus.JoyCare.service;

import com.modus.JoyCare.model.Rating;
import com.modus.JoyCare.repository.RatingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RatingService {

    @Autowired
    private RatingRepository ratingRepo;

    public Rating saveRating(Rating rating) {
        return ratingRepo.save(rating);
    }

    public List<Rating> getRatingsForService(Long serviceId) {
        return ratingRepo.findByServiceId(serviceId);
    }

    public Double getServiceAverageRating(Long serviceId) {
        return ratingRepo.getAverageRating(serviceId);
    }
}

