package com.priyanka.LMS.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.priyanka.LMS.models.Lesson;

public interface LessonRepo extends JpaRepository<Lesson, Integer> {

}
