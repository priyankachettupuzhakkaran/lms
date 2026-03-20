package com.priyanka.LMS.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.priyanka.LMS.models.Role;

public interface RolesRepo extends JpaRepository<Role, Integer> {
	public Optional<Role> findById(Long id);
}
