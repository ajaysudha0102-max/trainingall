package com.ey.model;
 
import java.time.LocalDate;
 
import com.fasterxml.jackson.annotation.JsonFormat;
 
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
 
@Entity
public class Staff {
 
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String firstName;
	private String department;
	@JsonFormat(pattern="dd/MM/yyyy",shape= JsonFormat.Shape.STRING)
	private LocalDate dob;
	private Integer exp;
	private Boolean active;
	@OneToOne(cascade=CascadeType.ALL)
	private Address address;
 
	public Long getId() {
		return id;
	}
 
	public void setId(Long id) {
		this.id = id;
	}
 
	public String getFirstName() {
		return firstName;
	}
 
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
 
	public String getDepartment() {
		return department;
	}
 
	public void setDepartment(String department) {
		this.department = department;
	}
 
	public LocalDate getDob() {
		return dob;
	}
 
	public void setDob(LocalDate dob) {
		this.dob = dob;
	}
 
	public Integer getExp() {
		return exp;
	}
 
	public void setExp(Integer exp) {
		this.exp = exp;
	}
 
	public Boolean getActive() {
		return active;
	}
 
	public void setActive(Boolean active) {
		this.active = active;
	}
 
	public Address getAddress() {
		return address;
	}
 
	public void setAddress(Address address) {
		this.address = address;
	}

}