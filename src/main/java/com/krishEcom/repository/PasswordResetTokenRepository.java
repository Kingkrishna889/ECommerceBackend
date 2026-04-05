package com.krishEcom.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.krishEcom.model.PasswordResetToken;

public interface PasswordResetTokenRepository extends JpaRepository<PasswordResetToken, Integer> {
	PasswordResetToken findByToken(String token);
}
