package com.mahaguide.controller;

import com.mahaguide.*;
import com.mahaguide.repository.ReviewRepository;
import com.mahaguide.model.Review;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@CrossOrigin(origins = {"http://127.0.0.1:5500", "http://localhost:5500"})
public class ReviewController {

    private final ReviewRepository reviewRepository;

    public ReviewController(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    // 🧭 Get reviews for a given entity
    @GetMapping("/{entityType}/{entityId}")
    public List<Review> getReviews(@PathVariable String entityType, @PathVariable Long entityId) {
        return reviewRepository.findByEntityTypeAndEntityId(entityType, entityId);
    }

    // ➕ Add a new review
    @PostMapping
    public ResponseEntity<Review> addReview(@RequestBody Review review) {
        if (review.getRating() < 1 || review.getRating() > 5) {
            return ResponseEntity.badRequest().build();
        }
        review.setCreatedAt(java.time.LocalDateTime.now());
        return ResponseEntity.ok(reviewRepository.save(review));
    }
}
