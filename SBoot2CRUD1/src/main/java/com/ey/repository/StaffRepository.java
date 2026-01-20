package com.ey.repository;
 
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ey.model.Staff;
 
@Repository
public interface StaffRepository extends JpaRepository<Staff, Long> {
	List<Staff> findByFirstName(String fname);
	List<Staff> findByDepartment(String dept);
	
	
	
	
	List<Staff> findByFirstNameIs(String name);
	List<Staff> findByFirstNameEquals(String name);
	
	List<Staff> findByFirstNameNot(String fname);
	List<Staff> findByFirstNameIsNot(String fname);
	
	List<Staff> findByFirstNameIsNull();
	List<Staff> findByFirstNameIsNotNull();
	
	List<Staff> findByFirstNameStartingWith(String fname);
	List<Staff> findByFirstNameEndingWith(String fname);
	List<Staff> findByFirstNameContaining(String fname);

	
	
	List<Staff> findByDepartmentOrderByFirstName(String dept);
	List<Staff> findByDepartmentOrderByFirstNameAsc(String dept);
	List<Staff> findByDepartmentOrderByFirstNameDesc(String dept);
	List<Staff> findDistinctByDepartment(String dept);
	
	List<Staff> findByFirstNameLike(String pattern);
	
	List<Staff> findByExpGreaterThan(Integer exp);
	List<Staff> findByExpGreaterThanEqual(Integer exp);
	List<Staff> findByExpLessThan(Integer exp);
	List<Staff> findByExpLessThanEqual(Integer exp);

	List<Staff> findByExpBetween(Integer from,Integer to);
	List<Staff> findByDepartmentAndExpGreaterThan(String d,Integer e);
	
	List<Staff> findByActive(Boolean status);
	List<Staff> findByActiveTrue();
	List<Staff> findByActiveFalse();
	List<Staff> findByFirstNameAndActive(String f,Boolean b);
	List<Staff> findByDobBefore(LocalDate dob);
	List<Staff> findByDobAfter(LocalDate dob);
	
//	List<Staff> findByAddresszipCode(Integer zip);
	
	List<Staff> findFirstByOrderByFirstName();
	List<Staff> findFirst5ByOrderByFirstName();
	
	List<Staff> findTop5ByOrderByFirstNameDesc();





	





	

	






	
 
}