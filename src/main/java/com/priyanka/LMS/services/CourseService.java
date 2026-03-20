package com.priyanka.LMS.services;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.priyanka.LMS.dto.CourseRequest;
import com.priyanka.LMS.dto.CourseResponse;
import com.priyanka.LMS.models.Course;
import com.priyanka.LMS.models.CourseCategory;
import com.priyanka.LMS.repositories.CourseCategoryRepo;
import com.priyanka.LMS.repositories.CourseRepo;

import java.io.IOException;

@Service
public class CourseService {
	@Autowired
	private CourseRepo courseRepo;
	@Autowired
	private CourseCategoryRepo categoryRepo;
	public List<CourseResponse> getCourses() {
		
		 List<Course> courses = courseRepo.findAll();
		 List<CourseResponse> courseResponse = new ArrayList<>();
		 for (Course course: courses) {
				CourseResponse courseRes = new CourseResponse();
				courseRes.setId(course.getId());
				courseRes.setTitle(course.getTitle());
				courseRes.setDescription(course.getDescription());
				courseRes.setCategory(course.getCategory().getTitle());
				courseRes.setPrice(course.getPrice());
				courseRes.setStatus(course.getStatus());
				courseResponse.add(courseRes);
			}
			return courseResponse;
	}
	public CourseResponse createCourse(CourseRequest courseRequest) {
		Course course = new Course();
		course.setTitle(courseRequest.getTitle());
		course.setDescription(courseRequest.getDescription());
		course.setPrice(courseRequest.getPrice());
		 CourseCategory category = categoryRepo.findByTitle(courseRequest.getCategory());
		 course.setCategory(category);
		course.setStatus(courseRequest.getStatus());
		Course createdCourse = courseRepo.save(course);
		CourseResponse resp =  new CourseResponse();
		resp.setId(createdCourse.getId());
		resp.setTitle(createdCourse.getTitle());
		resp.setDescription(createdCourse.getDescription());
		
		
		resp.setCategory(createdCourse.getCategory().getTitle());
		resp.setPrice(createdCourse.getPrice());
		resp.setStatus(createdCourse.getStatus());
		return resp;
	}
	public List<CourseResponse> createCourses(List<CourseRequest> courseRequests) {
		List<Course> courses = new ArrayList<>();
		for (CourseRequest courseRequest: courseRequests) {
			Course course = new Course();
			course.setTitle(courseRequest.getTitle());
			course.setDescription(courseRequest.getDescription());
			course.setPrice(courseRequest.getPrice());
			CourseCategory category = categoryRepo.findByTitle(courseRequest.getCategory());
			 course.setCategory(category);
//			course.setCategory(courseRequest.getCategory());
			course.setStatus(courseRequest.getStatus());
			courses.add(course);
		}
		List<Course> createdCourses = courseRepo.saveAll(courses);
		List<CourseResponse> createdCourseResponse = new ArrayList<>();
		for (Course course: createdCourses) {
			CourseResponse courseRes = new CourseResponse();
			courseRes.setId(course.getId());
			courseRes.setTitle(course.getTitle());
			courseRes.setDescription(course.getDescription());
			courseRes.setCategory(course.getCategory().getTitle());
			courseRes.setPrice(course.getPrice());
			courseRes.setStatus(course.getStatus());
			createdCourseResponse.add(courseRes);
		}
		return createdCourseResponse;
		
	}
	public void bulkUpload(MultipartFile file) {
		try {
		BufferedReader bf = new BufferedReader(new InputStreamReader(file.getInputStream()));
		String line;
		Map<String, Integer> headerMap = new HashMap<>();
		String headerLine = bf.readLine();
		String[] headers = headerLine.split(",");
		for(int i=0; i<headers.length; i++) {
			String cleanHeader = headers[i]
			        .replace("\uFEFF", "")   // remove BOM
			        .replace("\"", "")       // remove quotes
			        .trim()
			        .toLowerCase();
			headerMap.put(cleanHeader, i);
		}
		System.out.println(headerMap);
		
		List<Course> courses = new ArrayList<>();
		while((line = bf.readLine()) != null) {
			
			String[] data = line.split(",");
			Course course = new Course();
			
			course.setTitle(data[headerMap.get("title")].replace("\"", "").trim());
			course.setDescription(data[headerMap.get("description")].replace("\"", "").trim());
			Integer categoryId = null;
			try {
				categoryId = Integer.parseInt(data[headerMap.get("category")].replace("\"", "").trim());
			}
			catch(NumberFormatException e) {
				throw new RuntimeException("Invalid number format in CSV");
			}
			CourseCategory category = categoryRepo.findById(categoryId).orElseThrow(()->new RuntimeException("Category not found"));
			course.setCategory(category);
			Double price = null;
			try {
				price = Double.parseDouble(data[headerMap.get("price")].replace("\"", "").trim());
			}
			catch(NumberFormatException e) {
				throw new RuntimeException("Invalid number format in CSV");
			}
			course.setPrice(price);
			course.setStatus(data[headerMap.get("status")].replace("\"", "").trim());
			courses.add(course);
			
			
		}
		courseRepo.saveAll(courses);
		}catch(IOException e) {
			throw new RuntimeException("File read failed", e);
		}
		
	}

}
