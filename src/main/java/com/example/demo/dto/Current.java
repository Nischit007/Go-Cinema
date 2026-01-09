package com.example.demo.dto;

public class Current {
	private Long id;
	private CurrentMovieHall currentMovieHall;
	private String username;
	private String image;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public CurrentMovieHall getCurrentMovieHall() {
		return currentMovieHall;
	}
	public void setCurrentMovieHall(CurrentMovieHall currentMovieHall) {
		this.currentMovieHall = currentMovieHall;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getImage() {
		return image;
	}
	public void setImage(String image) {
		this.image = image;
	}
	
	
}
