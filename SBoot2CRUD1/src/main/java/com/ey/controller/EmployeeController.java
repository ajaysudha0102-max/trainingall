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

import com.ey.model.Employee;
import com.ey.service.EmployeeService;
 
@RestController
@RequestMapping("/emp")
public class EmployeeController {
 
	@Autowired
	private EmployeeService empService;
	
	@PostMapping
	public Employee addEmp(@RequestBody Employee emp) {
		return empService.addEmployee(emp);
	}
	
	@GetMapping
	public List<Employee> getAllEmps(){
		return empService.getAllEmployees();
		
	}
	@PutMapping
	public Employee updateEmp(@RequestBody Employee emp) {
		
		return empService.updateEmployee(emp);
	}
	@GetMapping("/{id}")
	public Employee getAllEmps(@PathVariable int id){
		return empService.getEmployee(id);
		
	}
	@DeleteMapping("/{id}")
	public String delEmpEmps(@PathVariable int id){
		return empService.delEmployee(id);
		
	}
}