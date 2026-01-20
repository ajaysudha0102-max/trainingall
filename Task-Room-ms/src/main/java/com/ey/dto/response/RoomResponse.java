package com.ey.dto.response;

public class RoomResponse {
	private String roomNumber;
	private String type;
	private Double pricePerNight;
	private String maxOcuupancy;
	public String getRoomNumber() {
		return roomNumber;
	}
	public void setRoomNumber(String roomNumber) {
		this.roomNumber = roomNumber;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public Double getPricePerNight() {
		return pricePerNight;
	}
	public void setPricePerNight(Double pricePerNight) {
		this.pricePerNight = pricePerNight;
	}
	public String getMaxOcuupancy() {
		return maxOcuupancy;
	}
	public void setMaxOcuupancy(String maxOcuupancy) {
		this.maxOcuupancy = maxOcuupancy;
	}
	public RoomResponse(String roomNumber, String type, Double pricePerNight, String maxOcuupancy) {
		super();
		this.roomNumber = roomNumber;
		this.type = type;
		this.pricePerNight = pricePerNight;
		this.maxOcuupancy = maxOcuupancy;
	}
	

}
