package com.ey.mapper;

import org.springframework.stereotype.Component;

import com.ey.dto.request.StudentSignupRequest;
import com.ey.dto.response.StudentResponse;
import com.ey.model.Student;

@Component
public class StudentMapper {
	
	//convert signuprequestobject to student entity
	public static Student SignuprequestToStudent(StudentSignupRequest req) {
		Student student = new Student();
		student.setFirstName(req.getFirstName());
		student.setPhone(req.getPhone());
		student.setEmail(req.getEmail());
		student.setUsername(req.getUsername());
		student.setPassword(req.getPassword());
		return student;
	}
	
	//convert student entity to studntresponse
	public static StudentResponse StudentToResponse(Student student) {
		StudentResponse response= new StudentResponse();
		response.setStudId(student.getStudId());
		response.setFirstName(student.getFirstName());
		response.setPhone(student.getPhone());
		response.setEmail(student.getEmail());
		
		return response;
	}

}
