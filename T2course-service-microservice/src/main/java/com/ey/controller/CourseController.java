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
 
import com.ey.dto.request.CreateCourseRequest;
import com.ey.dto.response.CourseResponse;
import com.ey.service.CourseService;
 
@RestController
@RequestMapping("/api/courses")
public class CourseController {
	@Autowired
	private CourseService courseService;
	@PostMapping
	public ResponseEntity<CourseResponse> createCourse(@RequestBody CreateCourseRequest request){
		CourseResponse response = courseService.createCourse(request);
		return new ResponseEntity<>(response,HttpStatus.CREATED);
	}
	@GetMapping("/{id}")
	public ResponseEntity<CourseResponse> createResponse(@PathVariable Long id){
		CourseResponse response = courseService.getCourseById(id);
		return ResponseEntity.ok(response);
	}
	@GetMapping
	public ResponseEntity<List<CourseResponse>> getAllCourses() {
		return ResponseEntity.ok(courseService.getAllCourses());
	}

 
}