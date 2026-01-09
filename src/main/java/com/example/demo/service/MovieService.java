package com.example.demo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.demo.dto.MovieDetails;
import com.example.demo.dto.MovieList;
import com.example.demo.model.Movie;
import com.example.demo.repository.MovieRepository;

@Service
public class MovieService {

    private final MovieRepository movieRepository;
    private final RatingService ratingService;
    private final ReviewService reviewService;

    public MovieService(MovieRepository movieRepository,RatingService ratingService,ReviewService reviewService) {
        this.movieRepository = movieRepository;
        this.ratingService=ratingService;
        this.reviewService=reviewService;
    }

    // CREATE
    public Movie create(Movie movie) {
        return movieRepository.save(movie);
    }
    
    public Movie findById(Long movieId) {
    	return movieRepository.findById(movieId)
    			 .orElseThrow(() -> new RuntimeException("Movie not found"));
    }

    // GET ALL (MovieList DTO)
    public List<MovieList> getAllMovies() {
        return movieRepository.findAll()
                .stream()
                .map(this::toMovieListDto)
                .collect(Collectors.toList());
    }

    // GET ONE (MovieDetails DTO)
    public MovieDetails getMovieDetails(Long id) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        return toMovieDetailsDto(movie);
    }

    // UPDATE
    public Movie update(Long id, Movie updatedMovie) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        movie.setTitle(updatedMovie.getTitle());
        movie.setGenre(updatedMovie.getGenre());
        movie.setDurationMinutes(updatedMovie.getDurationMinutes());
        movie.setCoverImage(updatedMovie.getCoverImage());
        movie.setReleaseDate(updatedMovie.getReleaseDate());
        movie.setPrice(updatedMovie.getPrice());
        movie.setDescription(updatedMovie.getDescription());
        movie.setPictures(updatedMovie.getPictures());

        return movieRepository.save(movie);
    }

    // DELETE
    public void delete(Long id) {
        movieRepository.deleteById(id);
    }

    // ================= DTO MAPPERS =================

    private MovieList toMovieListDto(Movie movie) {
        MovieList dto = new MovieList();
        dto.setId(movie.getId());
        dto.setTitle(movie.getTitle());
        dto.setDurationMinutes(movie.getDurationMinutes());
        dto.setCoverImage(movie.getCoverImage());
        dto.setPrice(movie.getPrice());
        dto.setDescription(movie.getDescription());

        // dummy rating
        dto.setRating(4L);

        return dto;
    }

    private MovieDetails toMovieDetailsDto(Movie movie) {
        MovieDetails dto = new MovieDetails();
        dto.setId(movie.getId());
        dto.setTitle(movie.getTitle());
        dto.setGenre(movie.getGenre());
        dto.setDurationMinutes(movie.getDurationMinutes());
        dto.setCoverImage(movie.getCoverImage());
        dto.setReleaseDate(movie.getReleaseDate());
        dto.setPrice(movie.getPrice());
        dto.setDescription(movie.getDescription());
        dto.setPictures(movie.getPictures());

        dto.setRating(ratingService.getTotalRating(movie.getId()));
        dto.setReviews(reviewService.getTotalReview(movie.getId()));

        return dto;
    }
}
