package com.ey.dto.response;

public class CourseResponse {

	private Long id;

	private String name;

	private Double fees;

	public CourseResponse() {

		super();

	}

	public CourseResponse(Long id, String name, Double fees) {

		super();

		this.id = id;

		this.name = name;

		this.fees = fees;

	}

	public Long getId() {

		return id;

	}

	public void setId(Long id) {

		this.id = id;

	}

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
