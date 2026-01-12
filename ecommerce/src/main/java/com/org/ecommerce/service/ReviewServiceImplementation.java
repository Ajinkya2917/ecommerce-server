package com.org.ecommerce.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.org.ecommerce.entity.Product;
import com.org.ecommerce.entity.Review;
import com.org.ecommerce.entity.User;
import com.org.ecommerce.exception.ProductException;
import com.org.ecommerce.repository.ProductRepository;
import com.org.ecommerce.repository.ReviewRepository;
import com.org.ecommerce.request.ReviewRequest;

@Service
public class ReviewServiceImplementation implements ReviewService {
	
	private ReviewRepository reviewRepository;
	private ProductService productService;
	private ProductRepository productRepository;
	
	public ReviewServiceImplementation(ReviewRepository reviewRepository,ProductService productService,
			ProductRepository productRepository) {
		this.productService=productService;
		this.reviewRepository = reviewRepository;
		this.productRepository=productRepository;
	}

	@Override
	public Review createReview(ReviewRequest req, User user) throws ProductException {
		Product product = productService.findProductById(req.getProductId());
		
		Review review = new Review();
		review.setUser(user);
		review.setProduct(product);
		review.setReview(req.getReview());
		review.setCreatedAt(LocalDateTime.now());
		return reviewRepository.save(review);
	}

	@Override
	public List<Review> getProductReview(Long productId) {
		
		return reviewRepository.getAllProductReview(productId);
	}

}
