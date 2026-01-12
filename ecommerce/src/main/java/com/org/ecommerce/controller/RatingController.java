package com.org.ecommerce.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import com.org.ecommerce.entity.Rating;
import com.org.ecommerce.entity.User;
import com.org.ecommerce.exception.ProductException;
import com.org.ecommerce.exception.UserException;
import com.org.ecommerce.request.RatingRequest;
import com.org.ecommerce.service.RatingServices;
import com.org.ecommerce.service.UserService;

@RestController
@RequestMapping("/api/ratings")
public class RatingController {
	
	private UserService userService;
	private RatingServices ratingServices;
	
	public RatingController(UserService userService,RatingServices ratingServices) {
		this.ratingServices=ratingServices;
		this.userService=userService;
		// TODO Auto-generated constructor stub
	}

//	@PostMapping("/create")
//	public ResponseEntity<Rating> createRatingHandler(@RequestBody RatingRequest req,@RequestHeader("Authorization") String jwt) throws UserException, ProductException{
//		User user=userService.findUserProfileByJwt(jwt);
//		Rating rating=ratingServices.createRating(req, user);
//		return new ResponseEntity<>(rating,HttpStatus.ACCEPTED);
//	}
	
	@PostMapping("/create")
	public ResponseEntity<Rating> createRatingHandler(
	        @RequestBody RatingRequest req,
	        Authentication authentication
	) throws UserException, ProductException {

	    String email = authentication.getName();
	    User user = userService.findUserByEmail(email);

	    Rating rating = ratingServices.createRating(req, user);
	    return new ResponseEntity<>(rating, HttpStatus.ACCEPTED);
	}

	
	@GetMapping("/product/{productId}")
	public ResponseEntity<List<Rating>> getProductsReviewHandler(@PathVariable Long productId){
	
		List<Rating> ratings=ratingServices.getProductsRating(productId);
		return new ResponseEntity<>(ratings,HttpStatus.OK);
	}
}

