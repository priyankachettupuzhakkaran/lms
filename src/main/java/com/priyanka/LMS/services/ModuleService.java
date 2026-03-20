package com.priyanka.LMS.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.priyanka.LMS.models.Course;
import com.priyanka.LMS.models.Module;
import com.priyanka.LMS.dto.ModuleRequest;
import com.priyanka.LMS.dto.ModuleResponse;
import com.priyanka.LMS.repositories.CourseRepo;
import com.priyanka.LMS.repositories.ModuleRepo;
@Service
public class ModuleService {
	@Autowired
	private ModuleRepo modRepo;
	@Autowired
	private CourseRepo courseRepo;
	public List<ModuleResponse> getModules() {
		List<Module> modules = modRepo.findAll();
		List<ModuleResponse> responses = new ArrayList<>();
		for (Module module:modules) {
			ModuleResponse moduleRes = new ModuleResponse();
			moduleRes.setId(module.getId());
			moduleRes.setName(module.getName());
			moduleRes.setCourseId(module.getCourse().getId());
			moduleRes.setOrderNumber(module.getOrderNumber());
			responses.add(moduleRes);
			
		}
		return responses;
	}
	public ModuleResponse addModule(ModuleRequest request) {
		Module module = new Module();
		module.setName(request.getName());
		Course course = courseRepo.findById(request.getCourseId()).orElseThrow(()->new RuntimeException("Course not found"));
		module.setCourse(course);
		module.setOrderNumber(request.getOrderNumber());
		modRepo.save(module);
		ModuleResponse moduleRes = new ModuleResponse();
		moduleRes.setId(module.getId());
		moduleRes.setName(module.getName());
		moduleRes.setCourseId(module.getCourse().getId());
		moduleRes.setOrderNumber(module.getOrderNumber());
		return moduleRes;
	}

}
