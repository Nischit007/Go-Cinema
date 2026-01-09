package com.example.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.MovieHall;
import com.example.demo.service.MovieHallService;

@RestController
@RequestMapping("/api/movie-halls")
public class MovieHallController {

    private final MovieHallService movieHallService;

    public MovieHallController(MovieHallService movieHallService) {
        this.movieHallService = movieHallService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<MovieHall> create(@RequestBody MovieHall hall) {
        return new ResponseEntity<>(movieHallService.create(hall), HttpStatus.CREATED);
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<MovieHall>> getAll() {
        return ResponseEntity.ok(movieHallService.findAll());
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<MovieHall> getById(@PathVariable Long id) {
        return ResponseEntity.ok(movieHallService.findById(id));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<MovieHall> update(
            @PathVariable Long id,
            @RequestBody MovieHall hall) {

        return ResponseEntity.ok(movieHallService.update(id, hall));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        movieHallService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
