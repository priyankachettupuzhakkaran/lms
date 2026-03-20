package com.priyanka.LMS.dto;

import com.priyanka.LMS.models.Module;

public class LessonRequest {
	
	private int moduleId;
	private String name;
	private int orderNumber;
	public LessonRequest(int moduleId, String name, int orderNumber) {
		super();
		
		this.moduleId = moduleId;
		this.name = name;
		this.orderNumber = orderNumber;
	}
	
	public int getModuleId() {
		return moduleId;
	}
	public void setModule(int moduleId) {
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
