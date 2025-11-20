package com.modus.JoyCare.controller;

import com.modus.JoyCare.model.Rating;
import com.modus.JoyCare.service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ratings")
public class RatingController {

    @Autowired
    private RatingService ratingService;

    @PostMapping
    public ResponseEntity<Rating> addRating(@RequestBody Rating rating) {
        return ResponseEntity.ok(ratingService.saveRating(rating));
    }

    @GetMapping("/service/{serviceId}")
    public ResponseEntity<List<Rating>> getRatings(@PathVariable Long serviceId) {
        return ResponseEntity.ok(ratingService.getRatingsForService(serviceId));
    }

    @GetMapping("/service/{serviceId}/average")
    public ResponseEntity<Double> getAvgRating(@PathVariable Long serviceId) {
        return ResponseEntity.ok(ratingService.getServiceAverageRating(serviceId));
    }
}

