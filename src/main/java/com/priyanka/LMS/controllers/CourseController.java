package com.priyanka.LMS.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.priyanka.LMS.dto.CourseRequest;
import com.priyanka.LMS.dto.CourseResponse;
import com.priyanka.LMS.models.Course;
import com.priyanka.LMS.services.CourseService;

@RestController
public class CourseController {
	@Autowired
	private CourseService courseService;
	@GetMapping("/courses")
	public List<CourseResponse> getCourses(){
		return courseService.getCourses();
		
	}
	@PostMapping("/course")
	
	public CourseResponse createCourse(@RequestBody CourseRequest course) {
		return courseService.createCourse(course);
	}
	@PostMapping("/courses")
	public List<CourseResponse> createCourse(@RequestBody List<CourseRequest> course) {
		return courseService.createCourses(course);
	}
	@PostMapping("/bulkUpload")
	public ResponseEntity<String>bulkUploadFile(@RequestParam MultipartFile file) {
		courseService.bulkUpload(file);
		return ResponseEntity.ok("file uploaded successfully");
	}

}
