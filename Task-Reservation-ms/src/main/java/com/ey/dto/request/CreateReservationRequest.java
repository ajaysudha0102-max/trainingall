package com.ey.dto.request;

public class CreateReservationRequest {
	private String checkInDate;
	private String CheckOutDate;
	private Double totalAmount;
	private String status;
	private Long roomId;
	public CreateReservationRequest(String checkInDate, String checkOutDate, Double totalAmount, String status,
			Long roomId) {
		super();
		this.checkInDate = checkInDate;
		this.CheckOutDate = checkOutDate;
		this.totalAmount = totalAmount;
		this.status = status;
		this.roomId = roomId;
	}
	public CreateReservationRequest() {
		super();
	}
	public String getCheckInDate() {
		return checkInDate;
	}
	public void setCheckInDate(String checkInDate) {
		this.checkInDate = checkInDate;
	}
	public String getCheckOutDate() {
		return CheckOutDate;
	}
	public void setCheckOutDate(String checkOutDate) {
		this.CheckOutDate = checkOutDate;
	}
	public Double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Long getRoomId() {
		return roomId;
	}
	public void setRoomId(Long roomId) {
		this.roomId = roomId;
	}
	
	

}
