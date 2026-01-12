package com.org.ecommerce.service;

import java.util.List;

import com.org.ecommerce.entity.Rating;
import com.org.ecommerce.entity.User;
import com.org.ecommerce.exception.ProductException;
import com.org.ecommerce.exception.UserException;
import com.org.ecommerce.request.RatingRequest;

public interface RatingService {
	
	public Rating createRating(RatingRequest req,User user)throws ProductException;
	public List<Rating>getProductRating(Long productId);

}
