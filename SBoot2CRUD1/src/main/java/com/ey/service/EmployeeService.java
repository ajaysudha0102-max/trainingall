package com.ey.service;
 
import java.util.List;

import com.ey.model.Employee;
 
public interface EmployeeService {
 
	Employee addEmployee(Employee emp);

	List<Employee> getAllEmployees();

	Employee updateEmployee(Employee emp);

	Employee getEmployee(int id);

	String delEmployee(int id);
 
}