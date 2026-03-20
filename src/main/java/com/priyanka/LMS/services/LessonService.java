package com.priyanka.LMS.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.priyanka.LMS.models.Module;

import com.priyanka.LMS.dto.LessonRequest;
import com.priyanka.LMS.dto.LessonResponse;
import com.priyanka.LMS.models.Lesson;
import com.priyanka.LMS.repositories.LessonRepo;
import com.priyanka.LMS.repositories.ModuleRepo;
@Service
public class LessonService {
	@Autowired
	private LessonRepo lessonRepo;
	@Autowired
	private ModuleRepo moduleRepo;
	public List<LessonResponse> getLessons() {
		List<Lesson> lessons = lessonRepo.findAll();
		List<LessonResponse> responses = new ArrayList<>();
		for(Lesson lesson: lessons) {
			LessonResponse response = new LessonResponse();
			response.setId(lesson.getId());
			response.setModuleId(lesson.getModule().getId());
			response.setName(lesson.getName());
			response.setOrderNumber(lesson.getOrderNumber());
			responses.add(response);
		}
		return responses;
	}

	public LessonResponse addLesson(LessonRequest request) {
		Lesson lesson = new Lesson();
		Module module = moduleRepo.findById(request.getModuleId()).orElseThrow(()->new RuntimeException("module not found"));
		lesson.setModule(module);
		lesson.setName(request.getName());
		lesson.setOrderNumber(request.getOrderNumber());
		Lesson lessonSaved = lessonRepo.save(lesson);
		LessonResponse response = new LessonResponse();
		response.setId(lessonSaved.getId());
		response.setModuleId(lessonSaved.getModule().getId());
		response.setName(lessonSaved.getName());
		response.setOrderNumber(lessonSaved.getOrderNumber());
		return response;
	}

}
