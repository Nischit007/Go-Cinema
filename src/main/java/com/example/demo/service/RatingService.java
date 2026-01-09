package com.example.demo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.demo.dto.RatingDto;
import com.example.demo.dto.UserDto;
import com.example.demo.model.Movie;
import com.example.demo.model.Rating;
import com.example.demo.model.User;
import com.example.demo.repository.MovieRepository;
import com.example.demo.repository.RatingRepository;
import com.example.demo.repository.UserRepository;

@Service
public class RatingService {

    private final RatingRepository ratingRepository;
    private final UserRepository userRepository;
    private final MovieRepository movieRepository;

    public RatingService(RatingRepository ratingRepository,
                         UserRepository userRepository,
                         MovieRepository movieRepository) {
        this.ratingRepository = ratingRepository;
        this.userRepository = userRepository;
        this.movieRepository = movieRepository;
    }

    /**
     * Create or update rating
     */
    public RatingDto createOrUpdate(Long movieId, Long userId, Long ratingValue) {

        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found"));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // check if rating already exists
        Rating rating = ratingRepository.findByMovieAndUser(movie, user)
                .orElse(new Rating());

        rating.setMovie(movie);
        rating.setUser(user);
        rating.setRating(ratingValue);

        return mapToDto(ratingRepository.save(rating));
    }

    /**
     * Get all ratings for a movie
     */
    public List<RatingDto> getByMovieId(Long movieId) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        return ratingRepository.findByMovie(movie)
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    /**
     * Get total rating count for a movie
     */
    public Long getTotalRating(Long movieId) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        return ratingRepository.countByMovie(movie);
    }

    /**
     * Delete rating
     */
    public void delete(Long ratingId, Long userId) {
        Rating rating = ratingRepository.findById(ratingId)
                .orElseThrow(() -> new RuntimeException("Rating not found"));

        if (!rating.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized to delete this rating");
        }

        ratingRepository.delete(rating);
    }

    private RatingDto mapToDto(Rating rating) {
        RatingDto dto = new RatingDto();
        dto.setId(rating.getId());
        dto.setRating(rating.getRating());

        UserDto userDto = new UserDto();
        userDto.setName(rating.getUser().getName());
        userDto.setEmail(rating.getUser().getEmail());
        userDto.setImage(rating.getUser().getImage());

        dto.setUser(userDto);
        return dto;
    }
}
