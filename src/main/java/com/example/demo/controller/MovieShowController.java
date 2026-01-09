package com.example.demo.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.MovieShowDto;
import com.example.demo.dto.SeatDto;
import com.example.demo.dto.ShowTime;
import com.example.demo.model.MovieShow;
import com.example.demo.service.MovieShowService;

@RestController
@RequestMapping("/api/shows")
public class MovieShowController {

    private final MovieShowService movieShowService;

    public MovieShowController(MovieShowService movieShowService) {
        this.movieShowService = movieShowService;
    }

    // CREATE SHOW
    @PostMapping("/movies/{movieId}/halls/{hallId}")
    public MovieShowDto create(@RequestBody MovieShow show,
    		@PathVariable("movieId") Long movieId,
    		@PathVariable("hallId") Long hallId
    		) {
        return movieShowService.createShow(show,movieId,hallId);
    }
    
    @GetMapping("/{showId}")
    public MovieShowDto getById(@PathVariable Long showId) {
        return movieShowService.getById(showId);
    }

    @PutMapping("/movies/{movieId}/halls/{hallId}")
    public MovieShowDto update(
            @PathVariable Long showId,
        	@PathVariable("movieId") Long movieId,
    		@PathVariable("hallId") Long hallId,
            @RequestBody MovieShowDto dto) {

        return movieShowService.update(showId, movieId, hallId, dto);
    }

    // AVAILABLE TIMES
    @GetMapping("/times")
    public List<ShowTime> getAvailableTimes(
            @RequestParam Long movieId,
            @RequestParam Long hallId,
            @RequestParam LocalDate date) {

        return movieShowService.getAvailableTimes(movieId, hallId, date);
    }

    // SEAT STATUS
    @GetMapping("/seats")
    public List<SeatDto> getSeats(
            @RequestParam Long movieId,
            @RequestParam Long hallId,
            @RequestParam LocalDate date,
            @RequestParam LocalTime startTime,
            @RequestParam LocalTime endTime) {

        return movieShowService.getSeats(
                movieId, hallId, date, startTime, endTime
        );
    }
}
