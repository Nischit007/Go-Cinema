package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Movie;
import com.example.demo.model.Rating;
import com.example.demo.model.User;

public interface RatingRepository extends JpaRepository<Rating, Long> {

    List<Rating> findByMovie(Movie movie);

    Optional<Rating> findByMovieAndUser(Movie movie, User user);

    Long countByMovie(Movie movie);
}
