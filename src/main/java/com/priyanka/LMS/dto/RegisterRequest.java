package com.priyanka.LMS.dto;

import java.util.Set;

import com.priyanka.LMS.models.Role;

public class RegisterRequest {
	private String username;
	private String password;
	private Set<Integer> roles;
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public Set<Integer> getRoles() {
		return roles;
	}
	public void setRoles(Set<Integer> roles) {
		this.roles = roles;
	}
	public RegisterRequest(String username, String password, Set<Integer> roles) {
		super();
		this.username = username;
		this.password = password;
		this.roles = roles;
	}
	

}
