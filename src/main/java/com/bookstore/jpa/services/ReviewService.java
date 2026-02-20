package com.bookstore.jpa.services;

import com.bookstore.jpa.dtos.ReviewRecordDto;
import com.bookstore.jpa.exceptions.ResourceNotFoundException;
import com.bookstore.jpa.models.BookModel;
import com.bookstore.jpa.models.ReviewModel;
import com.bookstore.jpa.repositories.BookRepository;
import com.bookstore.jpa.repositories.ReviewRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final BookRepository bookRepository;

    public ReviewService(ReviewRepository reviewRepository, BookRepository bookRepository) {
        this.reviewRepository = reviewRepository;
        this.bookRepository = bookRepository;
    }

    public List<ReviewModel> getAllReviews() {
        return reviewRepository.findAll();
    }

    public ReviewModel getReviewById(UUID id) {
        return reviewRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Review not found with id: " + id));
    }

    @Transactional
    public ReviewModel saveReview(ReviewRecordDto reviewRecordDto) {
        BookModel book = bookRepository.findById(reviewRecordDto.bookId())
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + reviewRecordDto.bookId()));
        
        ReviewModel review = new ReviewModel();
        review.setComment(reviewRecordDto.comment());
        review.setBook(book);
        return reviewRepository.save(review);
    }

    @Transactional
    public ReviewModel updateReview(UUID id, ReviewRecordDto reviewRecordDto) {
        ReviewModel review = reviewRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Review not found with id: " + id));
        
        BookModel book = bookRepository.findById(reviewRecordDto.bookId())
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + reviewRecordDto.bookId()));
        
        review.setComment(reviewRecordDto.comment());
        review.setBook(book);
        return reviewRepository.save(review);
    }

    @Transactional
    public void deleteReview(UUID id) {
        if (!reviewRepository.existsById(id)) {
            throw new ResourceNotFoundException("Review not found with id: " + id);
        }
        reviewRepository.deleteById(id);
    }
}
