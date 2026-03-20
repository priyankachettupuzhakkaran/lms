package com.priyanka.LMS.services;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.stereotype.Service;

import com.priyanka.LMS.dto.LoginRequest;
import com.priyanka.LMS.dto.RegisterRequest;
import com.priyanka.LMS.models.Role;
import com.priyanka.LMS.models.User;
import com.priyanka.LMS.repositories.RolesRepo;
import com.priyanka.LMS.repositories.UserRepo;
@Service
public class UserService {
	@Autowired
	private UserRepo repo;
	@Autowired
	private RolesRepo roleRepo;
	@Autowired 
	private AuthenticationManager authManager;
	private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
	@Autowired
	private JwtService jwtService;

	public User register(RegisterRequest request) {
		
		User user = new User();
		user.setUsername(request.getUsername());
		user.setPassword(encoder.encode(request.getPassword()));
		Set<Role> roles = request.getRoles().stream().map(id->roleRepo.findById(id).orElseThrow()).collect(Collectors.toSet()); 
		user.setRoles(roles);
		return repo.save(user);
	}
	public String login(LoginRequest request) {
		Authentication authentication = authManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
		if (authentication.isAuthenticated()) {
			return jwtService.generateToken(request.getUsername());
		}
		else return "fail";
		
	}

}
