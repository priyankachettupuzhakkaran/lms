package com.priyanka.LMS.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.priyanka.LMS.models.Course;
@Repository
public interface CourseRepo extends JpaRepository<Course, Integer> {
//	public List<Course> findAll();
//	public Course save(Course course);
}
