package com.priyanka.LMS.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.priyanka.LMS.models.Content;

@Repository
public interface ContentRepo extends JpaRepository<Content, Integer> {

}
