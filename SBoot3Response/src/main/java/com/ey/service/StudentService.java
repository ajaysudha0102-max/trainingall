package com.ey.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.ey.dto.request.StudentResetRequest;
import com.ey.dto.request.StudentSignupRequest;
import com.ey.dto.request.StudentUpdateRequest;
import com.ey.dto.response.StudentResponse;

public interface StudentService {

	ResponseEntity<?> addStudent(StudentSignupRequest request);

	ResponseEntity<?> getAllStudents();
	ResponseEntity<?> getStudentById(int id);
	 
	ResponseEntity<?> deleteStudent(int id);

	ResponseEntity<?> updateStudent(StudentUpdateRequest request);

	ResponseEntity<?> resetPassword(StudentResetRequest request);

	ResponseEntity<?> updateStud(StudentUpdateRequest student);

}
