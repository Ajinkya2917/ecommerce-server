package com.org.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.org.ecommerce.entity.Address;

public interface AddressRepository extends JpaRepository<Address,Long> {

}
