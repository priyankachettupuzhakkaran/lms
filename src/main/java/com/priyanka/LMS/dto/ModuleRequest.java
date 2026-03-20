package com.priyanka.LMS.dto;



public class ModuleRequest {
	private String name;
	private int courseId;
	private int orderNumber;
	public ModuleRequest(String name, int courseId, int orderNumber) {
		super();
		this.name = name;
		this.courseId = courseId;
		this.orderNumber = orderNumber;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getCourseId() {
		return this.courseId;
	}
	public void setCourse(int courseId) {
		this.courseId = courseId;
	}
	public int getOrderNumber() {
		return orderNumber;
	}
	public void setOrderNumber(int orderNumber) {
		this.orderNumber = orderNumber;
	}
	
}
