package com.org.ecommerce.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.org.ecommerce.entity.OrderItem;
import com.org.ecommerce.repository.OrderItemRepository;

@Service
public class OrderItemServiceImplementation implements OrderItemService{
	
	@Autowired
	private OrderItemRepository orderItemRepository;
	

	@Override
	public OrderItem createOrderItem(OrderItem orderItem) {
		
		return orderItemRepository.save(orderItem);
	}

}
