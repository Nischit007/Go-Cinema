package com.example.demo.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class MovieShowDto {

    private Long id;
    private MovieDto movie;
    private MovieHallDto hall;
    private LocalDate showDate;
    private LocalTime startTime;
    private LocalTime endTime;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public MovieDto getMovie() {
		return movie;
	}
	public void setMovie(MovieDto movie) {
		this.movie = movie;
	}
	public MovieHallDto getHall() {
		return hall;
	}
	public void setHall(MovieHallDto hall) {
		this.hall = hall;
	}
	public LocalDate getShowDate() {
		return showDate;
	}
	public void setShowDate(LocalDate showDate) {
		this.showDate = showDate;
	}
	public LocalTime getStartTime() {
		return startTime;
	}
	public void setStartTime(LocalTime startTime) {
		this.startTime = startTime;
	}
	public LocalTime getEndTime() {
		return endTime;
	}
	public void setEndTime(LocalTime endTime) {
		this.endTime = endTime;
	}

   
}
