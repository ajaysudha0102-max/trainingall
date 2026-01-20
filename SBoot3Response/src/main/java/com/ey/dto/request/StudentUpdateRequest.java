package com.ey.dto.request;

import com.ey.model.Student;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class StudentUpdateRequest {
	private Long studID;
	
	@Size(min=2,max=18,message="firstname must have atleast 2 characters")
	private String firstName;
	
	@Pattern(regexp="^[6-9][0-9]{9}$",message="phone numbers must have 10 didgits")
	private String phone;
	
	@NotEmpty(message="email should not be empty")
	@Email(message="invalid email")
	private String email;
	
	
	public void setStudID(Long studID) {
		this.studID = studID;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Long getStudID() {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	
	
	
	
	
	

}
