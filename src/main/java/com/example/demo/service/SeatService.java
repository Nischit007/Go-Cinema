package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.SeatPositionDto;
import com.example.demo.enums.SeatStatus;
import com.example.demo.model.MovieShow;
import com.example.demo.model.Seat;
import com.example.demo.repository.SeatRepository;

@Service
public class SeatService {

    private final SeatRepository seatRepository;

    public SeatService(SeatRepository seatRepository) {
        this.seatRepository = seatRepository;
    }

    /**
     * Find Seat entities for a list of SeatPositionDto for a specific show.
     * Throws RuntimeException if seat not found or already booked.
     */
    public List<Seat> findSeats(List<SeatPositionDto> positions, MovieShow show) {
        List<Seat> seats = new ArrayList<>();

        for (SeatPositionDto pos : positions) {
            Seat seat = seatRepository.findByShowAndRowNumberAndColumnNumber(show, pos.getRow(), pos.getColumn())
                    .orElseThrow(() -> new RuntimeException(
                            "Seat not found for show: row=" + pos.getRow() + ", column=" + pos.getColumn()
                    ));

            if (seat.getStatus() == SeatStatus.BOOKED) {
                throw new RuntimeException(
                        "Seat already booked: row=" + pos.getRow() + ", column=" + pos.getColumn()
                );
            }

            // Optional: mark as booked immediately (or do it after booking saved)
            seat.setStatus(SeatStatus.BOOKED);
            seats.add(seat);
        }

        return seats;
    }
}
