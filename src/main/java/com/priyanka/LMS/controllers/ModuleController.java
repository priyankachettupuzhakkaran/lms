package com.priyanka.LMS.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.priyanka.LMS.dto.ModuleRequest;
import com.priyanka.LMS.dto.ModuleResponse;
import com.priyanka.LMS.services.ModuleService;

@RestController
public class ModuleController {
	@Autowired
	private ModuleService modService;
	@GetMapping("/modules")
	public List<ModuleResponse> getModules() {
		return modService.getModules();
	}
	@PostMapping("/addModule")
	public ModuleResponse addModule(@RequestBody ModuleRequest request) {
		return modService.addModule(request);
	}

}
