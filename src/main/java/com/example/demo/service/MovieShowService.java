package com.example.demo.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.MovieDto;
import com.example.demo.dto.MovieHallDto;
import com.example.demo.dto.MovieShowDto;
import com.example.demo.dto.SeatDto;
import com.example.demo.dto.ShowTime;
import com.example.demo.enums.SeatStatus;
import com.example.demo.model.Movie;
import com.example.demo.model.MovieHall;
import com.example.demo.model.MovieShow;
import com.example.demo.model.Seat;
import com.example.demo.repository.MovieShowRepository;
import com.example.demo.repository.SeatRepository;

@Service
@Transactional
public class MovieShowService {

    private final MovieShowRepository showRepository;
    private final SeatRepository seatRepository;
    private final MovieHallService movieHallService;
    private final MovieService movieService;

    public MovieShowService(MovieShowRepository showRepository,
                            SeatRepository seatRepository,
                            MovieHallService movieHallService,
                            MovieService movieService
                            ) {
        this.showRepository = showRepository;
        this.seatRepository = seatRepository;
        this.movieHallService=movieHallService;
        this.movieService=movieService;
    }

    public MovieShowDto createShow(MovieShow show,Long movieId,Long hallId) {
    	MovieHall movieHall=movieHallService.findById(hallId);
    	Movie movie=movieService.findById(movieId);
    	
    	show.setHall(movieHall);
    	show.setMovie(movie);
        for (int r = 1; r <= 5; r++) {
            for (int c = 1; c <= 5; c++) {
                Seat seat = new Seat();
                seat.setRowNumber(r);
                seat.setColumnNumber(c);
                seat.setStatus(SeatStatus.AVAILABLE);
                seat.setShow(show);
                show.getSeats().add(seat);
            }
        }
        return mapToDto(show);
    }

    
    public MovieShowDto getById(Long showId) {

        MovieShow show = showRepository.findById(showId)
                .orElseThrow(() -> new RuntimeException("Movie show not found"));

        return mapToDto(show);
    }

    
    public MovieShowDto update(
            Long showId,
            Long movieId,
            Long hallId,
            MovieShowDto dto) {

        MovieShow show = showRepository.findById(showId)
                .orElseThrow(() -> new RuntimeException("Movie show not found"));

        if (movieId != null &&
            (show.getMovie() == null ||
             !movieId.equals(show.getMovie().getId()))) {

            Movie movie = movieService.findById(movieId);
            show.setMovie(movie);
        }

        if (hallId != null &&
            (show.getHall() == null ||
             !hallId.equals(show.getHall().getId()))) {

            MovieHall hall = movieHallService.findById(hallId);
            show.setHall(hall);
        }

        if (dto.getShowDate() != null) {
            show.setShowDate(dto.getShowDate());
        }

        if (dto.getStartTime() != null) {
            show.setStartTime(dto.getStartTime());
        }

        if (dto.getEndTime() != null) {
            show.setEndTime(dto.getEndTime());
        }

        return mapToDto(showRepository.save(show));
    }

    
    
    
    
    
    
    
    
    
    public List<ShowTime> getAvailableTimes(
            Long movieId,
            Long hallId,
            LocalDate date) {

        return showRepository
                .findByMovieIdAndHallIdAndShowDate(movieId, hallId, date)
                .stream()
                .map(show -> {
                    ShowTime st = new ShowTime();
                    st.setStartTime(show.getStartTime());
                    st.setEndTime(show.getEndTime());
                    return st;
                })
                .collect(Collectors.toList());
    }
    
    
    
    
    
    

    // ---------------- GET SEATS FOR SHOW ----------------
    public List<SeatDto> getSeats(
            Long movieId,
            Long hallId,
            LocalDate date,
            LocalTime start,
            LocalTime end) {

        MovieShow show = showRepository
                .findByMovieIdAndHallIdAndShowDateAndStartTimeAndEndTime(
                        movieId, hallId, date, start, end
                );

        if (show == null) {
            throw new RuntimeException("Show not found");
        }

        return seatRepository.findByShowId(show.getId())
                .stream()
                .map(this::mapSeat)
                .collect(Collectors.toList());
    }

    private SeatDto mapSeat(Seat seat) {
        SeatDto dto = new SeatDto();
        dto.setId(seat.getId());
        dto.setRowNumber(seat.getRowNumber());
        dto.setColumnNumber(seat.getColumnNumber());
        dto.setStatus(seat.getStatus());
        return dto;
    }
    
    
    private MovieShowDto mapToDto(MovieShow show) {

        MovieShowDto dto = new MovieShowDto();
        dto.setId(show.getId());
        dto.setShowDate(show.getShowDate());
        dto.setStartTime(show.getStartTime());
        dto.setEndTime(show.getEndTime());

        // Movie
        MovieDto movieDto = new MovieDto();
        movieDto.setId(show.getMovie().getId());
        movieDto.setTitle(show.getMovie().getTitle());
        movieDto.setCoverImage(show.getMovie().getCoverImage());
        dto.setMovie(movieDto);

        // Hall
        MovieHallDto hallDto = new MovieHallDto();
        hallDto.setName(show.getHall().getName());
        hallDto.setLocation(show.getHall().getLocation());
        dto.setHall(hallDto);

        return dto;
    }

	public MovieShow findById(Long showId) {
		return showRepository.findById(showId)
                .orElseThrow(() -> new RuntimeException("Movie show not found"));
	}
    
    
    
}
