package com.ey.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class StudentSignupRequest {
	@Size(min=2,max=18,message="firstname must have atleast 2 characters")
	private String firstName;
	
	@Pattern(regexp="^[6-9][0-9]{9}$",message="phone numbers must have 10 didgits")
	private String phone;
	
	@NotEmpty(message="email should not be empty")
	@Email(message="invalid email")
	private String email;
	
	@Size(min=2,max=10,message="username must have atleast 2 characters")
	private String username;
	
	private String password;
	private String confirmPassword;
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
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getConfirmPassword() {
		return confirmPassword;
	}
	public void setConfirmPassword(String confirmPassword) {
		this.confirmPassword = confirmPassword;
	}
	
	
	
	
	

}
