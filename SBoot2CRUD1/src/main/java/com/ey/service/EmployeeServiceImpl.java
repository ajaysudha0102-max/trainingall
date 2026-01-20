package com.ey.service;
 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ey.model.Employee;
import com.ey.repository.EmployeeRepository;
 
@Service
public class EmployeeServiceImpl implements EmployeeService{
 
	@Autowired
	private EmployeeRepository empRepo;
	@Override
	public Employee addEmployee(Employee emp) {
		return empRepo.save(emp);
	}
	@Override
	public List<Employee> getAllEmployees() {
		//List<Employee> emplist=empRepo.findAll();
	 return empRepo.findAll();
		// return emplist;
	}
	@Override
	public Employee updateEmployee(Employee emp) {
		// TODO Auto-generated method stub
		return empRepo.save(emp);
	}
	@Override
	public Employee getEmployee(int id) {
		return empRepo.findById(id).get();
	}
	@Override
	public String delEmployee(int id) {
		// TODO Auto-generated method stub
		if(empRepo.findById(id).isPresent()) {
			
		
		 empRepo.deleteById(id);
		return "deletd employee";
		}
		else 
			return "record not found";
					}
 
}