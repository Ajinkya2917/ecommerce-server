package com.org.ecommerce.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.org.ecommerce.entity.Cart;
import com.org.ecommerce.entity.CartItem;
import com.org.ecommerce.entity.Product;
import com.org.ecommerce.entity.User;
import com.org.ecommerce.exception.CartitemException;
import com.org.ecommerce.exception.UserException;
import com.org.ecommerce.repository.CartItemRepository;
import com.org.ecommerce.repository.CartRepository;


@Service
public class CartItemServiceImplementation implements CartItemService{
	
	private CartItemRepository cartItemRepository;
	private UserService userService;
	private CartRepository cartRepository;
	
	public CartItemServiceImplementation(CartItemRepository cartItemRepository,UserService userService,
			CartRepository cartRepository) {
		this.cartItemRepository=cartItemRepository;
		this.userService =userService;
		this.cartRepository=cartRepository;
	}

	@Override
	public CartItem createCartItem(CartItem cartItem) {
		cartItem.setQuantity(1);
		cartItem.setPrice(cartItem.getProduct().getPrice()*cartItem.getQuantity());
		cartItem.setDiscountedPrice(cartItem.getProduct().getDiscountedPrice()*cartItem.getQuantity());
		
		CartItem createdCartitem = cartItemRepository.save(cartItem);
		
		return createdCartitem;
	}

	@Override
	public CartItem updateCartItem(Long userId, Long id, CartItem cartItem) throws CartitemException, UserException {
		CartItem item = findCartItemById(id);
		User user = userService.findUserByID(item.getUserId());
		
		if(user.getId().equals(userId)) {
			item.setQuantity(cartItem.getQuantity());
			item.setPrice(item.getQuantity()*item.getProduct().getPrice());
			item.setDiscountedPrice(item.getProduct().getDiscountedPrice()*item.getQuantity());
		}
		return cartItemRepository.save(item);
	}

	@Override
	public CartItem isCartItemExist(Cart cart, Product product, String size, Long userId) {
		CartItem cartItem = cartItemRepository.isCartItemExist(cart, product, size, userId);
		return cartItem;
	}

	@Override
	public void removeCartItem(Long userId, Long cartItemId) throws CartitemException, UserException {
		CartItem cartItem = findCartItemById(cartItemId);
		User user = userService.findUserByID(cartItem.getUserId());
		
		User reqUser = userService.findUserByID(userId);
		
		if(user.getId().equals(reqUser.getId())) {
			cartItemRepository.deleteById(cartItemId);
		}
		else {
			throw new UserException("You Can't Remove Another User's Item");
		}
	}

	@Override
	public CartItem findCartItemById(Long cartItemId) throws CartitemException {
		Optional<CartItem> opt = cartItemRepository.findById(cartItemId);
		if(opt.isPresent()) {
			return opt.get();
		}
		throw new CartitemException("CartItem Not Found With Id-"+cartItemId);
	}

}
