package com.krishEcom.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.krishEcom.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

	
	public User findByEmail(String username);

}
