package com.example.demo.dto;

import java.util.List;

public class BookingResponseDto {
    private Long id;
    private Long showId;
    private Double totalPrice;
    private List<SeatPositionDto> seats;
    private MovieDto movie;
    private MovieHallDto movieHall;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getShowId() {
		return showId;
	}
	public void setShowId(Long showId) {
		this.showId = showId;
	}
	public Double getTotalPrice() {
		return totalPrice;
	}
	public void setTotalPrice(Double totalPrice) {
		this.totalPrice = totalPrice;
	}
	public List<SeatPositionDto> getSeats() {
		return seats;
	}
	public void setSeats(List<SeatPositionDto> seats) {
		this.seats = seats;
	}
	public MovieDto getMovie() {
		return movie;
	}
	public void setMovie(MovieDto movie) {
		this.movie = movie;
	}
	public MovieHallDto getMovieHall() {
		return movieHall;
	}
	public void setMovieHall(MovieHallDto movieHall) {
		this.movieHall = movieHall;
	}
    
    
}
