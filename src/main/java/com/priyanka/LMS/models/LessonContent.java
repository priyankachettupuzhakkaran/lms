package com.priyanka.LMS.models;

import java.time.LocalDateTime;
import java.util.Date;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
@Entity
public class LessonContent {
	@Id
	@GeneratedValue
	private int id;
	private String fileName;
	private String ContentType;
	private String filePath;
	private double fileSize;
	private String storageType;
	@ManyToOne
	private Lesson lesson;
	@CreationTimestamp
	private LocalDateTime createdAt;
	public LessonContent(int id, String fileName, String contentType, String filePath, double fileSize,
			String storageType, Lesson lesson, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.fileName = fileName;
		ContentType = contentType;
		this.filePath = filePath;
		this.fileSize = fileSize;
		this.storageType = storageType;
		this.lesson = lesson;
		this.createdAt = createdAt;
	}
	public LessonContent() {
		// TODO Auto-generated constructor stub
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	public String getContentType() {
		return ContentType;
	}
	public void setContentType(String contentType) {
		ContentType = contentType;
	}
	public String getFilePath() {
		return filePath;
	}
	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}
	public double getFileSize() {
		return fileSize;
	}
	public void setFileSize(double fileSize) {
		this.fileSize = fileSize;
	}
	public String getStorageType() {
		return storageType;
	}
	public void setStorageType(String storageType) {
		this.storageType = storageType;
	}
	public Lesson getLesson() {
		return this.lesson;
	}
	public void setLesson(Lesson lesson) {
		this.lesson = lesson;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	@Override
	public String toString() {
		return "LessonContent [id=" + id + ", fileName=" + fileName + ", ContentType=" + ContentType + ", filePath="
				+ filePath + ", fileSize=" + fileSize + ", storageType=" + storageType + ", createdAt=" + createdAt
				+ "]";
	}
	

	

}
