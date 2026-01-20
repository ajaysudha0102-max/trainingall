package com.ey.service;
 
import java.util.List;

import java.util.stream.Collectors;
 
import org.slf4j.Logger;

import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
 
import com.ey.dto.request.CreateCourseRequest;

import com.ey.dto.response.CourseResponse;

import com.ey.entity.Course;

import com.ey.mapper.CourseMapper;

import com.ey.repository.CourseRepository;
 
@Service

public class CourseService {

	Logger logger = LoggerFactory.getLogger(CourseService.class);

	@Autowired

	private CourseRepository courseRepository;

	@Autowired

	private CourseMapper courseMapper;

	public CourseResponse createCourse(CreateCourseRequest request) {

		Course course = courseMapper.toEntity(request);

		Course saved = courseRepository.save(course);

		return courseMapper.toResponse(saved);

	}

	public CourseResponse getCourseById(Long id) {

		logger.info("Get Course By Id "+id);

		Course course = courseRepository.findById(id)

				.orElseThrow(() -> new RuntimeException("Course not found"));

		return courseMapper.toResponse(course);

	}

	public List<CourseResponse> getAllCourses() {

		return courseRepository.findAll()

				.stream()

				.map(courseMapper::toResponse)

				.collect(Collectors.toList());

	}

 
}

 