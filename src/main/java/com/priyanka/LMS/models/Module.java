package com.priyanka.LMS.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Module {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	private String name;
	@ManyToOne
	private Course course;
	private int orderNumber;
	public Module(int id, String name, Course course, int orderNumber) {
		super();
		this.id = id;
		this.name = name;
		this.course = course;
		this.orderNumber = orderNumber;
	}
	public Module() {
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
	public Course getCourse() {
		return course;
	}
	public void setCourse(Course course) {
		this.course = course;
	}
	public int getOrderNumber() {
		return orderNumber;
	}
	public void setOrderNumber(int orderNumber) {
		this.orderNumber = orderNumber;
	}
	@Override
	public String toString() {
		return "Module [id=" + id + ", name=" + name + ", course=" + course + ", orderNumber=" + orderNumber + "]";
	}
	

}
