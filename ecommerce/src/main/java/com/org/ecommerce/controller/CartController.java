package com.org.ecommerce.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;



import com.org.ecommerce.entity.Cart;
import com.org.ecommerce.entity.CartItem;
import com.org.ecommerce.entity.User;
import com.org.ecommerce.exception.ProductException;
import com.org.ecommerce.exception.UserException;
import com.org.ecommerce.request.AddItemRequest;
import com.org.ecommerce.response.ApiResponse;
import com.org.ecommerce.service.CartService;
import com.org.ecommerce.service.UserService;

@RestController
@RequestMapping("/api/cart")
public class CartController {
	
	private CartService cartService;
	private UserService userService;
	
	public CartController(CartService cartService,UserService userService) {
		this.cartService=cartService;
		this.userService=userService;
	}
	
//	@GetMapping("/")
//	public ResponseEntity<Cart> findUserCartHandler(@RequestHeader("Authorization") String jwt) throws UserException{
//		
//		User user=userService.findUserProfileByJwt(jwt);
//		
//		Cart cart=cartService.findUserCart(user.getId());
//		
//		System.out.println("cart - "+cart.getUser().getEmail());
//		
//		return new ResponseEntity<Cart>(cart,HttpStatus.OK);
//	}
	
	@GetMapping("/")
	public ResponseEntity<Cart> findUserCartHandler() throws UserException {

	    Authentication auth = SecurityContextHolder.getContext().getAuthentication();
	    String email = auth.getName();

	    User user = userService.findUserByEmail(email);
	    Cart cart = cartService.findUserCart(user.getId());

	    return new ResponseEntity<>(cart, HttpStatus.OK);
	}

	
//	@PutMapping("/add")
//	public ResponseEntity<CartItem> addItemToCart(@RequestBody AddItemRequest req, 
//			@RequestHeader("Authorization") String jwt) throws UserException, ProductException{
//		
//		User user=userService.findUserProfileByJwt(jwt);
//		
//		CartItem item = cartService.addCartItem(user.getId(), req);
//		
//		ApiResponse res= new ApiResponse("Item Added To Cart Successfully",true);
//		
//		return new ResponseEntity<>(item,HttpStatus.ACCEPTED);
//		
//	}
	
	@PutMapping("/add")
	public ResponseEntity<CartItem> addItemToCart(
	        @RequestBody AddItemRequest req) throws UserException, ProductException {

	    Authentication auth = SecurityContextHolder.getContext().getAuthentication();
	    String email = auth.getName();

	    User user = userService.findUserByEmail(email);
	    CartItem item = cartService.addCartItem(user.getId(), req);

	    return new ResponseEntity<>(item, HttpStatus.ACCEPTED);
	}
	

}
