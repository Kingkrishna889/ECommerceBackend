package com.krishEcom.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.krishEcom.model.Cart;

public interface CartRepository extends JpaRepository<Cart, Long> {

	 Cart findByUserId(Long userId);
}
