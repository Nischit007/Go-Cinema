package com.example.demo.dto;

import com.example.demo.enums.SeatStatus;
import com.example.demo.model.MovieShow;


import jakarta.persistence.ManyToOne;

public class SeatDto {


    private Long id;

    private int rowNumber;    
    private int columnNumber; 
    private SeatStatus status;
    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public int getRowNumber() {
		return rowNumber;
	}
	public void setRowNumber(int rowNumber) {
		this.rowNumber = rowNumber;
	}
	public int getColumnNumber() {
		return columnNumber;
	}
	public void setColumnNumber(int columnNumber) {
		this.columnNumber = columnNumber;
	}
	public SeatStatus getStatus() {
		return status;
	}
	public void setStatus(SeatStatus status) {
		this.status = status;
	}

    
    
    
}
