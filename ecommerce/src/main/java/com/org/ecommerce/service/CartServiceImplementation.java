//package com.org.ecommerce.service;
//
//import org.springframework.stereotype.Service;
//
//import com.org.ecommerce.entity.Cart;
//import com.org.ecommerce.entity.CartItem;
//import com.org.ecommerce.entity.Product;
//import com.org.ecommerce.entity.User;
//import com.org.ecommerce.exception.ProductException;
//import com.org.ecommerce.repository.CartRepository;
//import com.org.ecommerce.request.AddItemRequest;
//
//@Service
//public class CartServiceImplementation implements CartService{
//	
//	private CartRepository cartRepository;
//	private CartItemService cartItemService;
//	private ProductService productService;
//	
//	public CartServiceImplementation(CartRepository cartRepository,CartItemService cartItemService,
//			ProductService productService) {
//		this.cartItemService=cartItemService;
//		this.cartRepository = cartRepository;
//		this.productService = productService;
//		
//	}
//
//	@Override
//	public Cart createCart(User user) {
//		Cart cart = new Cart();
//		cart.setUser(user);
//		
//		
//		return cartRepository.save(cart);
//	}
//
//	@Override
//	public String addCartItem(Long userId, AddItemRequest req) throws ProductException {
//		Cart cart = cartRepository.findByUserId(userId);
//		Product product = productService.findProductById(req.getProductId());
//		
//		CartItem isPresent = cartItemService.isCartItemExist(cart, product, null, userId);
//		if(isPresent==null) {
//			CartItem cartItem = new CartItem();
//			cartItem.setProduct(product);
//			cartItem.setQuantity(cartItem.getQuantity());
//			cartItem.setUserId(userId);
//			
//			int price = req.getQuantity()*product.getDiscountedPrice();
//			cartItem.setPrice(price);
//			cartItem.setSize(req.getSize());
//			
//			CartItem createdCartItem = cartItemService.createCartItem(cartItem);
//			cart.getCartItems().add(createdCartItem);
//		}
//		return "Item Add to cart";
//	}
//
//	@Override
//	public Cart findUserCart(Long userId) {
//		Cart cart = cartRepository.findByUserId(userId);
//		int totalPrice = 0;
//		int totalDiscountedPrice = 0;
//		int totalItem = 0;
//		
//		for(CartItem cartItem : cart.getCartItems()) {
//			totalPrice=totalPrice+cartItem.getPrice();
//			totalDiscountedPrice=totalDiscountedPrice+cartItem.getDiscountedPrice();
//			totalItem=totalItem+cartItem.getQuantity();
//			
//		}
//		
//		cart.setTotalDiscountedPrice(totalDiscountedPrice);
//		cart.setTotalItem(totalItem);
//		cart.setTotalPrice(totalPrice);
//		cart.setDiscount(totalPrice-totalDiscountedPrice);
//		return cartRepository.save(cart);
//	}
//
//}


package com.org.ecommerce.service;

import org.springframework.stereotype.Service;

import com.org.ecommerce.entity.Cart;
import com.org.ecommerce.entity.CartItem;
import com.org.ecommerce.entity.Product;
import com.org.ecommerce.entity.User;
import com.org.ecommerce.exception.ProductException;
import com.org.ecommerce.repository.CartRepository;
import com.org.ecommerce.request.AddItemRequest;

@Service
public class CartServiceImplementation implements CartService {

	private CartRepository cartRepository;
	private CartItemService cartItemService;
	private ProductService productService;
	
	
	public CartServiceImplementation(CartRepository cartRepository,CartItemService cartItemService,
			ProductService productService) {
		this.cartRepository=cartRepository;
		this.productService=productService;
		this.cartItemService=cartItemService;
	}

	@Override
	public Cart createCart(User user) {
		
		Cart cart = new Cart();
		cart.setUser(user);
		Cart createdCart=cartRepository.save(cart);
		return createdCart;
	}
	
	public Cart findUserCart(Long userId) {
		Cart cart =	cartRepository.findByUserId(userId);
		int totalPrice=0;
		int totalDiscountedPrice=0;
		int totalItem=0;
		for(CartItem cartsItem : cart.getCartItems()) {
			totalPrice+=cartsItem.getPrice();
			totalDiscountedPrice+=cartsItem.getDiscountedPrice();
			totalItem+=cartsItem.getQuantity();
		}
		
		cart.setTotalPrice(totalPrice);
		cart.setTotalItem(cart.getCartItems().size());
		cart.setTotalDiscountedPrice(totalDiscountedPrice);
		cart.setDiscount(totalPrice-totalDiscountedPrice);
		cart.setTotalItem(totalItem);
		
		return cartRepository.save(cart);
		
	}

	@Override
	public CartItem addCartItem(Long userId, AddItemRequest req) throws ProductException {
		Cart cart=cartRepository.findByUserId(userId);
		Product product=productService.findProductById(req.getProductId());
		
		CartItem isPresent=cartItemService.isCartItemExist(cart, product, req.getSize(),userId);
		
		if(isPresent == null) {
			CartItem cartItem = new CartItem();
			cartItem.setProduct(product);
			cartItem.setCart(cart);
			cartItem.setQuantity(req.getQuantity());
			cartItem.setUserId(userId);
			
			
			int price=req.getQuantity()*product.getDiscountedPrice();
			cartItem.setPrice(price);
			cartItem.setSize(req.getSize());
			
			CartItem createdCartItem=cartItemService.createCartItem(cartItem);
			cart.getCartItems().add(createdCartItem);
			return createdCartItem;
		}
		
		
		return isPresent;
	}

}

