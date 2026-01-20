package com.ey.mapper;

 
import org.springframework.stereotype.Component;

import com.ey.dto.request.CreateStudentRequest;
import com.ey.dto.response.StudentResponse;
import com.ey.entity.Student;
 
@Component
public class StudentMapper {
	public StudentResponse toResponse(Student student) {
		return new StudentResponse(student.getId(), student.getFirstName(),
		student.getLastName(), student.getEmail());
 
		}
	public Student toEntity(CreateStudentRequest request) {
		Student student = new Student();
		student.setFirstName(request.getFirstName());
		student.setLastName(request.getLastName());
		student.setEmail(request.getEmail());
		student.setCourseId(request.getCourseId());
		return student;
	}
 
 
}