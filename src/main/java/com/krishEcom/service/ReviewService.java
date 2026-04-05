package com.krishEcom.service;

import com.krishEcom.exception.ReviewNotFoundException;
import com.krishEcom.model.Product;
import com.krishEcom.model.Review;
import com.krishEcom.model.User;
import com.krishEcom.request.CreateReviewRequest;

import javax.naming.AuthenticationException;
import java.util.List;

public interface ReviewService {

    Review createReview(CreateReviewRequest req,
                        User user,
                        Product product);

    List<Review> getReviewsByProductId(Long productId);

    Review updateReview(Long reviewId,
                        String reviewText,
                        double rating,
                        Long userId) throws ReviewNotFoundException, AuthenticationException;


    void deleteReview(Long reviewId, Long userId) throws ReviewNotFoundException, AuthenticationException;

}
