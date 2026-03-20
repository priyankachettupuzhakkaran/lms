package com.priyanka.LMS.models;

public class CourseInstructor {
	private int id;
	private User course;
	private User user;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public User getCourse() {
		return course;
	}
	public void setCourse(User course) {
		this.course = course;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public CourseInstructor(int id, User course, User user) {
		super();
		this.id = id;
		this.course = course;
		this.user = user;
	}
	

}
