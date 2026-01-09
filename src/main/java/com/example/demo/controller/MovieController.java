package com.example.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.MovieDetails;
import com.example.demo.dto.MovieList;
import com.example.demo.model.Movie;
import com.example.demo.service.MovieService;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<Movie> create(@RequestBody Movie movie) {
        return new ResponseEntity<>(movieService.create(movie), HttpStatus.CREATED);
    }

    // LIST (MovieList DTO)
    @GetMapping
    public ResponseEntity<List<MovieList>> getAll() {
        return ResponseEntity.ok(movieService.getAllMovies());
    }

    // DETAILS (MovieDetails DTO)
    @GetMapping("/{id}")
    public ResponseEntity<MovieDetails> getOne(@PathVariable Long id) {
        return ResponseEntity.ok(movieService.getMovieDetails(id));
    }


    @PutMapping("/{id}")
    public ResponseEntity<Movie> update(
            @PathVariable Long id,
            @RequestBody Movie movie) {

        return ResponseEntity.ok(movieService.update(id, movie));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        movieService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
