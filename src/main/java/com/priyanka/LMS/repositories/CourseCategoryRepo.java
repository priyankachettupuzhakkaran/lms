package com.priyanka.LMS.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.priyanka.LMS.models.CourseCategory;
@Repository
public interface CourseCategoryRepo extends JpaRepository<CourseCategory, Integer> {
public CourseCategory findByTitle(String title);
}
