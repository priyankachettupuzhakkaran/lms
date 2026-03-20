package com.priyanka.LMS.repositories;

import java.util.List;
import com.priyanka.LMS.models.Module;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface ModuleRepo extends JpaRepository<Module, Integer> {
	public List<Module> findAll();
}
