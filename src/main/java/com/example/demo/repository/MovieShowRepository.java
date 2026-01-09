package com.example.demo.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.MovieShow;

public interface MovieShowRepository extends JpaRepository<MovieShow, Long> {

    List<MovieShow> findByMovieIdAndHallIdAndShowDate(
            Long movieId,
            Long hallId,
            LocalDate showDate
    );

    MovieShow findByMovieIdAndHallIdAndShowDateAndStartTimeAndEndTime(
            Long movieId,
            Long hallId,
            LocalDate showDate,
            java.time.LocalTime startTime,
            java.time.LocalTime endTime
    );
}
