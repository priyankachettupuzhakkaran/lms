package com.priyanka.LMS.dto;

import com.priyanka.LMS.models.Module;

public class LessonResponse {
	private int id;
	private int moduleId;
	private String name;
	private int orderNumber;
	public LessonResponse(int id, int moduleId, String name, int orderNumber) {
		super();
		this.id = id;
		this.moduleId = moduleId;
		this.name = name;
		this.orderNumber = orderNumber;
	}
	public LessonResponse() {
		// TODO Auto-generated constructor stub
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getModuleId() {
		return moduleId;
	}
	public void setModuleId(int moduleId) {
		this.moduleId = moduleId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getOrderNumber() {
		return orderNumber;
	}
	public void setOrderNumber(int orderNumber) {
		this.orderNumber = orderNumber;
	}
}
