package com.ey.mapper;
 
import org.springframework.stereotype.Component;
 
import com.ey.dto.request.CreateCourseRequest;
import com.ey.dto.response.CourseResponse;
import com.ey.entity.Course;
 
@Component
public class CourseMapper {
	public CourseResponse toResponse(Course course) {
		return new CourseResponse(course.getId(),course.getName(),course.getFees());
	}
	public Course toEntity(CreateCourseRequest request) {
		Course course = new Course();
		course.setName(request.getName());
		course.setFees(request.getFees());
		return course;
	}
 
}