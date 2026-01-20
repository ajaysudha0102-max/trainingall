package com.ey.dto.response;

public class ReservationResponse {
	private Long id;
	private String checkInDate;
	private String CheckOutDate;
	private Double totalAmount;
	private String status;
	//private Long roomId;
	private RoomResponse room;

	public ReservationResponse() {
		super();
	}
	public ReservationResponse(Long id, String checkInDate, String checkOutDate, Double totalAmount, String status) {
		super();
		this.id = id;
		this.checkInDate = checkInDate;
		this.CheckOutDate = checkOutDate;
		this.totalAmount = totalAmount;
		this.status = status;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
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
	public RoomResponse getRoom() {
		return room;
	}
	public void setRoom(RoomResponse room) {
		this.room = room;
	}
	
	

}
