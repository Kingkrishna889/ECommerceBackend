package com.krishEcom.service;


import com.krishEcom.exception.WishlistNotFoundException;
import com.krishEcom.model.Product;
import com.krishEcom.model.User;
import com.krishEcom.model.Wishlist;

public interface WishlistService {

    Wishlist createWishlist(User user);

    Wishlist getWishlistByUserId(User user);

    Wishlist addProductToWishlist(User user, Product product) throws WishlistNotFoundException;

}

