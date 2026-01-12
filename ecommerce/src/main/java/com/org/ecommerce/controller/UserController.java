package com.org.ecommerce.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;


import com.org.ecommerce.entity.User;
import com.org.ecommerce.exception.UserException;
import com.org.ecommerce.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {
	
	private UserService userService;
	
	public UserController(UserService userService) {
		this.userService=userService;
	}
	
//	@GetMapping("/profile")
//	public ResponseEntity<User> getUserProfileHandler(@RequestHeader("Authorization") String jwt) throws UserException{
//
//		System.out.println("/api/users/profile");
//		User user=userService.findUserProfileByJwt(jwt);
//		return new ResponseEntity<User>(user,HttpStatus.ACCEPTED);
//	}
	
	@GetMapping("/profile")
	public ResponseEntity<User> getUserProfileHandler() throws UserException {

	    Authentication authentication =
	            SecurityContextHolder.getContext().getAuthentication();

	    String email = authentication.getName(); // comes from JwtValidator

	    User user = userService.findUserByEmail(email);

	    return ResponseEntity.ok(user);
	}


}
