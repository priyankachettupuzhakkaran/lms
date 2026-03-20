package com.priyanka.LMS.dto;

public class ModuleResponse {
	private int id;
	private String name;
	private int courseId;
	private int orderNumber;
	public ModuleResponse(int id, String name, int courseId, int orderNumber) {
		super();
		this.id = id;
		this.name = name;
		this.courseId = courseId;
		this.orderNumber = orderNumber;
	}
	public ModuleResponse() {
		// TODO Auto-generated constructor stub
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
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
	public void setCourseId(int courseId) {
		this.courseId = courseId;
	}
	public int getOrderNumber() {
		return orderNumber;
	}
	public void setOrderNumber(int orderNumber) {
		this.orderNumber = orderNumber;
	}
	
}
