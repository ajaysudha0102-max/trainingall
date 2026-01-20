package com.ey.dto;

import com.ey.enums.Role;

public class SignupRequest {
	private String name;
	private String password;
	private String email;
	private String username;
	private Role role;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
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
	public Role getRole() {
		return role;
	}
	public void setRole(Role role) {
		this.role = role;
	}

	public SignupRequest(String name, String email, String username, String password, Role role) {
		super();
		this.name = name;
		this.email = email;
		this.username = username;
		this.password = password;
		this.role = role;
	}
	public SignupRequest() {
		super();
	}
	

}
