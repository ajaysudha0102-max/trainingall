package com.ey.controller;
 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ey.dto.request.CreateStudentRequest;
import com.ey.dto.response.StudentResponse;
import com.ey.service.StudentService;
 
@RestController
@RequestMapping("/api/students")
public class StudentController {

	@Autowired

	private StudentService studentService;

	@PostMapping

	public ResponseEntity<StudentResponse> createStudent(@RequestBody CreateStudentRequest request){

		StudentResponse response = studentService.createStudent(request);

		return new ResponseEntity<>(response, HttpStatus.CREATED);

	}

	@GetMapping("/{id}")

	public ResponseEntity<StudentResponse> getStudent(@PathVariable Long id) {

	StudentResponse response = studentService.getStudentById(id);

	return ResponseEntity.ok(response);
 
	}

	@GetMapping

	public ResponseEntity<List<StudentResponse>> getAllStudents() {

	return ResponseEntity.ok(studentService.getAllStudents());

	}
 
}

 