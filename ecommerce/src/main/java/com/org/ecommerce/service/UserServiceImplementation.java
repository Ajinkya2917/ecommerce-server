package com.org.ecommerce.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.org.ecommerce.config.JwtProvider;
import com.org.ecommerce.entity.User;
import com.org.ecommerce.exception.UserException;
import com.org.ecommerce.repository.UserRepository;

@Service
public class UserServiceImplementation implements UserService {
	
	private UserRepository userRepository;
	private JwtProvider jwtProvider;
	
	public UserServiceImplementation(UserRepository userRepository,JwtProvider jwtProvider) {
		this.jwtProvider=jwtProvider;
		this.userRepository = userRepository;
	}

	@Override
	public User findUserByID(Long id) throws UserException {
		Optional<User> user = userRepository.findById(id);
		if(user.isPresent()) {
			return user.get();
		}
		throw new UserException("UserNot Found With Id :"+id);
	}
//
//	@Override
//	public User findUserProfileByJwt(String jwt) throws UserException {
//		String email = jwtProvider.getEmilFromToken(jwt);
//		User user = userRepository.findByEmail(email);
//		
//		if(user == null) {
//			throw new UserException("User Not Found With Email :"+email);
//		}
//		return user;
//	}
	
	@Override
	public User findUserByEmail(String email) throws UserException {

	    User user = userRepository.findByEmail(email);

	    if (user == null) {
	        throw new UserException("User Not Found With Email: " + email);
	    }

	    return user;
	}


}
