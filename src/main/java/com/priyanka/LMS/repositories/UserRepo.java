package com.priyanka.LMS.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.priyanka.LMS.models.User;
@Repository
public interface UserRepo extends JpaRepository<User, Integer> {
	public User save(User user);
	public User findByUsername(String username);
}
