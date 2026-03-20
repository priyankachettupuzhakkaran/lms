package com.priyanka.LMS.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.priyanka.LMS.dto.LessonRequest;
import com.priyanka.LMS.dto.LessonResponse;
import com.priyanka.LMS.services.LessonService;

@RestController
public class LessonController {
	@Autowired
	private LessonService lessonService;

	@GetMapping("/getLessons")
	public List<LessonResponse> getLessons(){
		return lessonService.getLessons();
	}
	@PostMapping("/addLesson")
	public LessonResponse addLesson(@RequestBody LessonRequest request) {
		return lessonService.addLesson(request);
	}
}
