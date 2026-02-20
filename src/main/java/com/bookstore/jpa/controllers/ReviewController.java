package com.bookstore.jpa.controllers;

import com.bookstore.jpa.dtos.ReviewRecordDto;
import com.bookstore.jpa.models.ReviewModel;
import com.bookstore.jpa.services.ReviewService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/bookstore/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @GetMapping
    public ResponseEntity<List<ReviewModel>> getAllReviews() {
        return ResponseEntity.status(HttpStatus.OK).body(reviewService.getAllReviews());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReviewModel> getReviewById(@PathVariable UUID id) {
        return ResponseEntity.status(HttpStatus.OK).body(reviewService.getReviewById(id));
    }

    @PostMapping
    public ResponseEntity<ReviewModel> saveReview(@RequestBody @Valid ReviewRecordDto reviewRecordDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reviewService.saveReview(reviewRecordDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReviewModel> updateReview(@PathVariable UUID id, @RequestBody @Valid ReviewRecordDto reviewRecordDto) {
        return ResponseEntity.status(HttpStatus.OK).body(reviewService.updateReview(id, reviewRecordDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteReview(@PathVariable UUID id) {
        reviewService.deleteReview(id);
        return ResponseEntity.status(HttpStatus.OK).body("Review deleted successfully.");
    }
}
