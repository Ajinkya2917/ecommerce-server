package com.org.ecommerce.service;

import java.util.List;


import com.org.ecommerce.entity.Review;
import com.org.ecommerce.entity.User;
import com.org.ecommerce.exception.ProductException;
import com.org.ecommerce.request.ReviewRequest;


public interface ReviewService {
	public Review createReview(ReviewRequest req,User user)throws ProductException;
	public List<Review>getProductReview(Long productId);
}
