package com.ey.service;
 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ey.model.Book;
import com.ey.model.Employee;
import com.ey.model.Staff;
import com.ey.repository.BookRepository;
import com.ey.repository.EmployeeRepository;
import com.ey.repository.StaffRepository;
 
@Service
public class StaffServiceImpl implements StaffService{
 
	@Autowired
	private StaffRepository staffRepo;

	@Override
	public Staff addStaff(Staff staff) {
		return staffRepo.save(staff);
	}

	@Override
	public List<Staff> getAllStaffs() {
		 return staffRepo.findAll();
	}

	@Override
	public Staff updateStaff(Staff staff) {
		// TODO Auto-generated method stub
		return staffRepo.save(staff);
	}

	@Override
	public Staff getStaff(int id) {
		// TODO Auto-generated method stub
		return staffRepo.findById((long) id).get();
	}

	@Override
	public String delStaff(int id) {
		if(staffRepo.findById((long) id).isPresent()) {
			
			
			 staffRepo.deleteById((long) id);
			return "deletd book";
			}
			else 
				return "record not found";
						}

	@Override
	public List<Staff> getStaffByName(String name) {
		return staffRepo.findByFirstName(name);
	}

	@Override
	public List<Staff> getStaffByDept(String name) {
		// TODO Auto-generated method stub
		return staffRepo.findByDepartment(name);
	}

	@Override
	public List<Staff> getfindByExpGreaterThan(int exp) {
		return staffRepo.findByExpGreaterThan(exp);
	}

	@Override
	public List<Staff> getfindByExpBetween(int from, int to) {
		// TODO Auto-generated method stub
		return staffRepo.findByExpBetween(from, to);
	}

	@Override
	public List<Staff> getfindByDepartmentAndExpGreaterThan(String dept, int exp) {
		// TODO Auto-generated method stub
		return staffRepo.findByDepartmentAndExpGreaterThan(dept, exp);
	}

	}

	
	
	 
	

	

 
