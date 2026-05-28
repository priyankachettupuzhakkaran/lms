package com.priyanka.LMS.controllers;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.priyanka.LMS.dto.LoginRequest;
import com.priyanka.LMS.dto.RegisterRequest;
import com.priyanka.LMS.models.User;
import com.priyanka.LMS.services.UserService;

@RestController
public class UserController {
	@Autowired
	private UserService service;
	private static final Logger log = LoggerFactory.getLogger(UserController.class);
	@PostMapping("/register")
	public User register(@RequestBody RegisterRequest request) {
		if ((request.getRoles()==null)||(request.getRoles().isEmpty())) {
			log.warn("Role info not provided at the time of registration");
		}
		return service.register(request);
	}
	@PostMapping("/login")
	public String login(@RequestBody LoginRequest request) {
		return service.login(request);
	}
 
}
