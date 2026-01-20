package com.ey.service;
 
import java.util.List;

import com.ey.model.Book;
import com.ey.model.Employee;
import com.ey.model.Staff;
 
public interface StaffService {

	Staff addStaff(Staff staff);

	List<Staff> getAllStaffs();

	Staff updateStaff(Staff staff);

	Staff getStaff(int id);

	String delStaff(int id);


	List<Staff> getStaffByName(String name);

	List<Staff> getStaffByDept(String name);

	List<Staff> getfindByExpGreaterThan(int exp);

	List<Staff> getfindByExpBetween(int from, int to);

	List<Staff> getfindByDepartmentAndExpGreaterThan(String dept, int exp);

	
	
 
}