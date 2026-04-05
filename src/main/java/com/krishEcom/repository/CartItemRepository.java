package com.krishEcom.repository;

import com.krishEcom.model.Cart;
import com.krishEcom.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import com.krishEcom.model.CartItem;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {


    CartItem findByCartAndProductAndSize(Cart cart, Product product, String size);


}
