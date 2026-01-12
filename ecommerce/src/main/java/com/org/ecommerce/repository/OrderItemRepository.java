package com.org.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.org.ecommerce.entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem,Long>{

}
