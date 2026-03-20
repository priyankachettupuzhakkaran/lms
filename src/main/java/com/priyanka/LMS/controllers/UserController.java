package com.priyanka.LMS.controllers;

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
	@PostMapping("/register")
	public User register(@RequestBody RegisterRequest request) {
		return service.register(request);
	}
	@PostMapping("/login")
	public String login(@RequestBody LoginRequest request) {
		return service.login(request);
	}
 
}
