package com.org.ecommerce.service;

import com.org.ecommerce.entity.Cart;
import com.org.ecommerce.entity.CartItem;
import com.org.ecommerce.entity.Product;
import com.org.ecommerce.exception.CartitemException;
import com.org.ecommerce.exception.UserException;

public interface CartItemService {
	
	public CartItem createCartItem(CartItem cartItem);
	
	public CartItem updateCartItem(Long userId,Long id,CartItem cartItem)throws CartitemException,UserException;
	
	public CartItem isCartItemExist(Cart cart,Product product,String size,Long userId);
	
	public void removeCartItem(Long userId,Long cartItemId)throws CartitemException,UserException;
	
	public CartItem findCartItemById(Long cartItemId)throws CartitemException;

}
