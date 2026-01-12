package com.org.ecommerce.service;

import com.org.ecommerce.entity.User;
import com.org.ecommerce.exception.UserException;

public interface UserService {
	public User findUserByID(Long id) throws UserException;
	
	User findUserByEmail(String email) throws UserException;

	
//	public User findUserProfileByJwt(String jwt) throws UserException;

}
