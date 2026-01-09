package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.config.JwtProvider;
import com.example.demo.dto.ReviewDto;
import com.example.demo.service.ReviewService;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping("/{movieId}")
    public ReviewDto create(
            @PathVariable Long movieId,
            @RequestBody ReviewDto dto,
            @RequestHeader("Authorization") String jwt) {

        Long userId = JwtProvider.getUserIdFromToken(jwt);
        return reviewService.create(movieId, dto.getReview(), userId);
    }

    @PutMapping("/{reviewId}")
    public ReviewDto update(
            @PathVariable Long reviewId,
            @RequestBody ReviewDto dto,
            @RequestHeader("Authorization") String jwt) {

        Long userId = JwtProvider.getUserIdFromToken(jwt);
        return reviewService.update(reviewId, dto.getReview(),userId);
    }

    @DeleteMapping("/{reviewId}")
    public void delete(
            @PathVariable Long reviewId,
            @RequestHeader("Authorization") String jwt) {

    	   Long userId = JwtProvider.getUserIdFromToken(jwt);
        reviewService.delete(reviewId,userId);
    }

    @GetMapping("/movie/{movieId}")
    public List<ReviewDto> getAllByMovieId(@PathVariable Long movieId) {
        return reviewService.getByMovieId(movieId);
    }
}
