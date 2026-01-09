package com.example.demo.dto;

import com.example.demo.model.Movie;
import com.example.demo.model.User;

import jakarta.persistence.ManyToOne;

public class ReviewDto {
    private Long id;
	private String review;
	private UserDto user;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	
	public String getReview() {
		return review;
	}
	public void setReview(String review) {
		this.review = review;
	}
	public UserDto getUser() {
		return user;
	}
	public void setUser(UserDto user) {
		this.user = user;
	}
	
	
}
