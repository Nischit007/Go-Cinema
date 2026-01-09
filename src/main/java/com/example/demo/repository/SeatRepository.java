package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.enums.SeatStatus;
import com.example.demo.model.MovieShow;
import com.example.demo.model.Seat;

public interface SeatRepository extends JpaRepository<Seat, Long> {

    List<Seat> findByShowId(Long showId);

    List<Seat> findByShowIdAndStatus(Long showId, SeatStatus status);

	Optional<Seat> findByShowAndRowNumberAndColumnNumber(MovieShow show, int row, int column);
}
