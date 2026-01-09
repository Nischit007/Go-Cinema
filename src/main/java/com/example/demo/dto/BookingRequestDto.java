package com.example.demo.dto;

import java.util.List;


public class BookingRequestDto {
	  
	    private Long id;
	    private Long showId;
	    private Double totalPrice;
	    private List<SeatPositionDto> seats;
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


	
}
