package com.ey.service;
 
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.ey.dto.request.CreateStudentRequest;
import com.ey.dto.response.CourseResponse;
import com.ey.dto.response.StudentResponse;
import com.ey.entity.Student;
import com.ey.feignclients.CourseFeignclient;
import com.ey.mapper.StudentMapper;
import com.ey.repository.StudentRepository;
 
@Service
public class StudentService {
Logger logger = LoggerFactory.getLogger(StudentService.class);
	@Autowired
	private StudentRepository StudentRepository;
	@Autowired
	private StudentMapper StudentMapper;
	@Autowired
	private CourseFeignclient courseFeignClient;
	public CourseResponse getCourse(@PathVariable Long id) {
	ResponseEntity<CourseResponse>response = courseFeignClient.getCourse(id);
	return response.getBody();
	}
	public StudentResponse createStudent(CreateStudentRequest request) {
		Student student = StudentMapper.toEntity(request);
		Student saved = StudentRepository.save(student);
		StudentResponse response = StudentMapper.toResponse(saved);
		response.setCourse(getCourse(saved.getCourseId()));
 
		return response;
	}
	public StudentResponse getStudentById(Long id) {
		logger.info("Get Student By Id "+id);
		Student Student = StudentRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("student not found"));
		StudentResponse response = StudentMapper.toResponse(Student);
		response.setCourse(getCourse(Student.getCourseId()));
		return response;
	}

	public List<StudentResponse> getAllStudents() {
		return StudentRepository.findAll()
				.stream()
				.map(StudentMapper::toResponse)
				.collect(Collectors.toList());
	}
 
}