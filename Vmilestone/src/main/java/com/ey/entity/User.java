package com.ey.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
public class User {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank
	private String name;
	
	@Email
	private String email;
	private String phone;
	private String kycStatus;
	private LocalDate createdDate;

	
	@OneToOne(mappedBy="user")
	private Wallet wallet;


	public User() {
		super();
	}


	public User(Long id, String name, String email, String phone, String kycStatus, LocalDate createdDate,
			Wallet wallet) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.kycStatus = kycStatus;
		this.createdDate = createdDate;
		this.wallet = wallet;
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


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getPhone() {
		return phone;
	}


	public void setPhone(String phone) {
		this.phone = phone;
	}


	public String getKycStatus() {
		return kycStatus;
	}


	public void setKycStatus(String kycStatus) {
		this.kycStatus = kycStatus;
	}


	public LocalDate getCreatedDate() {
		return createdDate;
	}


	public void setCreatedDate(LocalDate createdDate) {
		this.createdDate = createdDate;
	}


	public Wallet getWallet() {
		return wallet;
	}


	public void setWallet(Wallet wallet) {
		this.wallet = wallet;
	}
	
	
}
