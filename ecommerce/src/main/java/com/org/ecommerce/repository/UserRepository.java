package com.org.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.org.ecommerce.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	public User findByEmail(String email);

}
