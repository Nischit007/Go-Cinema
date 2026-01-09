package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.BookingRequestDto;
import com.example.demo.dto.BookingResponseDto;
import com.example.demo.dto.MovieDto;
import com.example.demo.dto.MovieHallDto;
import com.example.demo.dto.SeatDto;
import com.example.demo.dto.SeatPositionDto;
import com.example.demo.model.Booking;
import com.example.demo.model.Movie;
import com.example.demo.model.MovieHall;
import com.example.demo.model.MovieShow;
import com.example.demo.model.Seat;
import com.example.demo.model.User;
import com.example.demo.repository.BookingRepository;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserService userService;
    private final MovieShowService showService;
    private final SeatService seatService;

    public BookingService(
            BookingRepository bookingRepository,
            UserService userService,
            MovieShowService showService,
            SeatService seatService
    ) {
        this.bookingRepository = bookingRepository;
        this.userService = userService;
        this.showService = showService;
        this.seatService = seatService;
    }

 
    public BookingResponseDto create(Long showId, Long userId, BookingRequestDto dto) {

        User user = userService.findById(userId);
        MovieShow show = showService.findById(showId);

        // Pass the show to seatService to get seats for this specific show
        List<Seat> seats = seatService.findSeats(dto.getSeats(), show);

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setShow(show);
        booking.setTotalPrice(dto.getTotalPrice());
        booking.setBookedSeats(seats);

        return mapToResponse(bookingRepository.save(booking));
    }

    // READ
    public BookingResponseDto getById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        return mapToResponse(booking);
    }

    
    public BookingResponseDto update(Long bookingId, BookingRequestDto dto) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (dto.getTotalPrice() != null) {
            booking.setTotalPrice(dto.getTotalPrice());
        }

        if (dto.getSeats() != null) {
            // Use existing show for the booking to fetch the seats
            booking.setBookedSeats(seatService.findSeats(dto.getSeats(), booking.getShow()));
        }

        return mapToResponse(bookingRepository.save(booking));
    }


    public void delete(Long bookingId) {
        bookingRepository.deleteById(bookingId);
    }
    private BookingResponseDto mapToResponse(Booking booking) {

        BookingResponseDto dto = new BookingResponseDto();
        dto.setId(booking.getId());
        dto.setShowId(booking.getShow().getId());
        dto.setTotalPrice(booking.getTotalPrice());

        // Map list of seats
        dto.setSeats(booking.getBookedSeats().stream()
                .map(this::mapSeat)
                .map(seat -> {
                    SeatPositionDto pos = new SeatPositionDto();
                    pos.setRow(seat.getRowNumber());
                    pos.setColumn(seat.getColumnNumber());
                    return pos;
                })
                .toList());

        dto.setMovie(mapMovie(booking.getShow().getMovie()));
        dto.setMovieHall(mapMovieHall(booking.getShow().getHall()));

        return dto;
    }

    private SeatDto mapSeat(Seat seat) {
        SeatDto dto = new SeatDto();
        dto.setId(seat.getId());
        dto.setRowNumber(seat.getRowNumber());
        dto.setColumnNumber(seat.getColumnNumber());
        dto.setStatus(seat.getStatus());
        return dto;
    }

    private MovieDto mapMovie(Movie movie) {
        if (movie == null) return null;

        MovieDto movieDto = new MovieDto();
        movieDto.setId(movie.getId());
        movieDto.setTitle(movie.getTitle());
        movieDto.setCoverImage(movie.getCoverImage());
        return movieDto;
    }

    private MovieHallDto mapMovieHall(MovieHall hall) {
        if (hall == null) return null;

        MovieHallDto hallDto = new MovieHallDto();
        hallDto.setName(hall.getName());
        hallDto.setLocation(hall.getLocation());
        return hallDto;
    }

}
