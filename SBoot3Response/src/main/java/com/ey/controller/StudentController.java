package com.ey.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ey.dto.request.StudentResetRequest;
import com.ey.dto.request.StudentSignupRequest;
import com.ey.dto.request.StudentUpdateRequest;
import com.ey.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/stud")
public class StudentController{
	
	@Autowired
	private StudentService studentService;
	
	@PostMapping
	public ResponseEntity<?> signUp(@Valid @RequestBody StudentSignupRequest request) {
		return studentService.addStudent(request);
	//	return response;
		
		
	}
	@GetMapping
	public ResponseEntity<?> getAllStudents(){

		return  studentService.getAllStudents();
	}
	@GetMapping("/get/{id}")
	public ResponseEntity<?> getStudentById(@PathVariable int id){

		return studentService.getStudentById(id);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteStudent(@PathVariable int id){

		return studentService.deleteStudent(id);
	}
	@PutMapping
	public ResponseEntity<?> UpdateStudent(@Valid @RequestBody StudentUpdateRequest request) {
		return studentService.updateStudent(request);
	}	
	@PutMapping("/reset")
	public ResponseEntity<?> resetPassword(@Valid @RequestBody StudentResetRequest request) {
		return studentService.resetPassword(request);
	}
		
	
	
	

}
