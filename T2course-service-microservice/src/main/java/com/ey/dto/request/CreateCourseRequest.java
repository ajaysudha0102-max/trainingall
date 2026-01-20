package com.ey.dto.request;
 
public class CreateCourseRequest {
	private String name;
	private Double fees;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Double getFees() {
		return fees;
	}
	public void setFees(Double fees) {
		this.fees = fees;
	}

 
}