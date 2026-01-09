package com.example.demo.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.config.JwtProvider;
import com.example.demo.dto.BookingRequestDto;
import com.example.demo.dto.BookingResponseDto;
import com.example.demo.service.BookingService;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }


    @PostMapping("/show/{showId}")
    public BookingResponseDto createBooking(
            @PathVariable Long showId,
            @RequestHeader("Authorization") String jwt,
            @RequestBody BookingRequestDto dto
    ) {
        Long userId = JwtProvider.getUserIdFromToken(jwt);
        return bookingService.create(showId, userId, dto);
    }


    @GetMapping("/{bookingId}")
    public BookingResponseDto getBooking(@PathVariable Long bookingId) {
        return bookingService.getById(bookingId);
    }


    @PutMapping("/{bookingId}")
    public BookingResponseDto updateBooking(
            @PathVariable Long bookingId,
            @RequestBody BookingRequestDto dto
    ) {
        return bookingService.update(bookingId, dto);
    }


    @DeleteMapping("/{bookingId}")
    public void deleteBooking(@PathVariable Long bookingId) {
        bookingService.delete(bookingId);
    }
}
