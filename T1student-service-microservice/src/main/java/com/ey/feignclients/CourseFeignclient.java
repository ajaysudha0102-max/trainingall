package com.ey.feignclients;
 
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.ey.dto.response.CourseResponse;
 
//@FeignClient(url="${course.service.url}", name="courseFeignClient", path="/api/courses")
@FeignClient(name="course-service",path="/api/courses")
public interface CourseFeignclient {
		@GetMapping("/{id}")
		public ResponseEntity<CourseResponse> getCourse(@PathVariable Long id);
	
 
}