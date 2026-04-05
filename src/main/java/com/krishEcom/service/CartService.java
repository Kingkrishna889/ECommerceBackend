package com.krishEcom.service;

import com.krishEcom.exception.ProductException;
import com.krishEcom.model.Cart;
import com.krishEcom.model.CartItem;
import com.krishEcom.model.Product;
import com.krishEcom.model.User;

public interface CartService {
	
	public CartItem addCartItem(User user,
								Product product,
								String size,
								int quantity) throws ProductException;
	
	public Cart findUserCart(User user);

}
