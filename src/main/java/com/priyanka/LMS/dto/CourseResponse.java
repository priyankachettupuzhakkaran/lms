package com.priyanka.LMS.dto;

import com.priyanka.LMS.models.CourseCategory;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class CourseResponse {
	private int id;
	private String title;
	private String description;
	private String category;
	private double price;
	private String status;
	public CourseResponse(int id, String title, String description, String category, double price,
			String status) {
		super();
		this.id = id;
		this.title = title;
		this.description = description;
		this.category = category;
		this.price = price;
		this.status = status;
	}
	public CourseResponse() {
		// TODO Auto-generated constructor stub
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
}
