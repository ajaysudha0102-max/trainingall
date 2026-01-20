package com.ey.controller;
 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ey.model.Book;
import com.ey.model.Employee;
import com.ey.model.Staff;
import com.ey.service.BookService;
import com.ey.service.StaffService;
 
@RestController
@RequestMapping("/jpa")
public class StaffController {
 
	@Autowired
	private StaffService staffService;
	
	@PostMapping
	public Staff addStaff(@RequestBody Staff staff) {
		return staffService.addStaff(staff);
	}
	
	@GetMapping
	public List<Staff> getAllStaffs(){
		return staffService.getAllStaffs();
		
	}
	@PutMapping
	public Staff updateStaff(@RequestBody Staff staff) {
		
		return staffService.updateStaff(staff);
	}
	@GetMapping("/{id}")
	public Staff getAlltaffs(@PathVariable int id){
		return staffService.getStaff(id);
		
	}
	@DeleteMapping("/{id}")
	public String delStaff(@PathVariable int id){
		return staffService.delStaff(id);
		
	}
	
	
	@GetMapping("/fname/{name}")
	public List<Staff> getAllStaffByName(@PathVariable String name){
		return  staffService.getStaffByName(name);	
	}

	@GetMapping("/dept/{name}")
	public List<Staff> getAllStaffByDept(@PathVariable String name){
		return  staffService.getStaffByDept(name);	
	}
	@GetMapping("/exp/{exp}")
	public List<Staff> getfindByExpGreaterThan(@PathVariable int exp){
		return  staffService.getfindByExpGreaterThan(exp);	
	}
	@GetMapping("/exp/{from}/{to}")
	public List<Staff> getfindByExpBetween(@PathVariable int from,@PathVariable int to){
		return  staffService.getfindByExpBetween(from,to);	
	}
	@GetMapping("/deptandexp/{dept}/{exp}")
	public List<Staff> getfindByExpAndDept(@PathVariable String dept,@PathVariable int exp){
		return  staffService.getfindByDepartmentAndExpGreaterThan(dept,exp);	
	}
	
	
}