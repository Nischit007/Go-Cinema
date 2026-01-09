package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.config.JwtProvider;
import com.example.demo.dto.RatingDto;
import com.example.demo.service.RatingService;

@RestController
@RequestMapping("/api/rating")
public class RatingController {

    private final RatingService ratingService;

    public RatingController(RatingService ratingService) {
        this.ratingService = ratingService;
    }


    @PostMapping("/{movieId}")
    public RatingDto createOrUpdate(
            @PathVariable Long movieId,
            @RequestBody RatingDto dto,
            @RequestHeader("Authorization") String jwt) {

        Long userId = JwtProvider.getUserIdFromToken(jwt);
        return ratingService.createOrUpdate(movieId, userId, dto.getRating());
    }


    @GetMapping("/movie/{movieId}")
    public List<RatingDto> getAllByMovieId(@PathVariable Long movieId) {
        return ratingService.getByMovieId(movieId);
    }


    @GetMapping("/movie/{movieId}/count")
    public Long getTotalRating(@PathVariable Long movieId) {
        return ratingService.getTotalRating(movieId);
    }


    @DeleteMapping("/{ratingId}")
    public void delete(
            @PathVariable Long ratingId,
            @RequestHeader("Authorization") String jwt) {

        Long userId = JwtProvider.getUserIdFromToken(jwt);
        ratingService.delete(ratingId, userId);
    }
}
