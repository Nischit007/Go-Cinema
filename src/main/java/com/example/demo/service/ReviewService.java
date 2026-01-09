package com.example.demo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.ReviewDto;
import com.example.demo.dto.UserDto;
import com.example.demo.model.Movie;
import com.example.demo.model.Review;
import com.example.demo.model.User;
import com.example.demo.repository.MovieRepository;
import com.example.demo.repository.ReviewRepository;
import com.example.demo.repository.UserRepository;

@Service
@Transactional
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final MovieRepository movieRepository;
    private final UserRepository userRepository;

    public ReviewService(
            ReviewRepository reviewRepository,
            MovieRepository movieRepository,
            UserRepository userRepository) {
        this.reviewRepository = reviewRepository;
        this.movieRepository = movieRepository;
        this.userRepository = userRepository;
    }


    public ReviewDto create(Long movieId, String reviewText, Long userId) {

        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Review review = new Review();
        review.setMovie(movie);
        review.setUser(user);
        review.setReview(reviewText);

        return mapToDto(reviewRepository.save(review));
    }


    public ReviewDto update(Long reviewId, String reviewText, Long userId) {

        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        // Ownership check
        if (!review.getUser().getId().equals(userId)) {
            throw new RuntimeException("You are not allowed to update this review");
        }

        review.setReview(reviewText);
        return mapToDto(reviewRepository.save(review));
    }


    public void delete(Long reviewId, Long userId) {

        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        // Ownership check
        if (!review.getUser().getId().equals(userId)) {
            throw new RuntimeException("You are not allowed to delete this review");
        }

        reviewRepository.delete(review);
    }


    public List<ReviewDto> getByMovieId(Long movieId) {

        return reviewRepository.findByMovieId(movieId)
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }
    
    public Long getTotalReview(Long movieId) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        return reviewRepository.countByMovie(movie);
    }

 
    private ReviewDto mapToDto(Review review) {

        ReviewDto dto = new ReviewDto();
        dto.setId(review.getId());
        dto.setReview(review.getReview());

        User user = review.getUser();

        UserDto userDto = new UserDto();
        userDto.setName(user.getName());
        userDto.setEmail(user.getEmail());
        userDto.setImage(user.getImage());

        dto.setUser(userDto);

        return dto;
    }
}
