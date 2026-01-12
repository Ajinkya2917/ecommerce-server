package com.org.ecommerce.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import com.org.ecommerce.entity.CartItem;
import com.org.ecommerce.entity.User;
import com.org.ecommerce.exception.CartitemException;
import com.org.ecommerce.exception.UserException;
import com.org.ecommerce.response.ApiResponse;
import com.org.ecommerce.service.CartItemService;
import com.org.ecommerce.service.UserService;

@RestController
@RequestMapping("/api/cart_items")
//@Tag(name="Cart Item Management", description = "create cart item delete cart item")
public class CartItemController {

	private CartItemService cartItemService;
	private UserService userService;
	
	public CartItemController(CartItemService cartItemService,UserService userService) {
		this.cartItemService=cartItemService;
		this.userService=userService;
	}
	
//	@DeleteMapping("/{cartItemId}")
//	public ResponseEntity<ApiResponse>deleteCartItemHandler(@PathVariable Long cartItemId, @RequestHeader("Authorization")String jwt) throws CartitemException, UserException{
//		
//		User user=userService.findUserProfileByJwt(jwt);
//		cartItemService.removeCartItem(user.getId(), cartItemId);
//		
//		ApiResponse res=new ApiResponse("Item Remove From Cart",true);
//		
//		return new ResponseEntity<ApiResponse>(res,HttpStatus.ACCEPTED);
//	}
//	
//	@PutMapping("/{cartItemId}")
//	public ResponseEntity<CartItem>updateCartItemHandler(@PathVariable Long cartItemId, @RequestBody CartItem cartItem, @RequestHeader("Authorization")String jwt) throws CartitemException, UserException{
//		
//		User user=userService.findUserProfileByJwt(jwt);
//		
//		CartItem updatedCartItem =cartItemService.updateCartItem(user.getId(), cartItemId, cartItem);
//		
//		//ApiResponse res=new ApiResponse("Item Updated",true);
//		
//		return new ResponseEntity<>(updatedCartItem,HttpStatus.ACCEPTED);
//	}
	
	@DeleteMapping("/{cartItemId}")
	public ResponseEntity<ApiResponse> deleteCartItemHandler(
	        @PathVariable Long cartItemId
	) throws CartitemException, UserException {

	    Authentication auth = SecurityContextHolder.getContext().getAuthentication();
	    String email = auth.getName();   // set in JwtValidator

	    User user = userService.findUserByEmail(email);

	    cartItemService.removeCartItem(user.getId(), cartItemId);

	    ApiResponse res = new ApiResponse("Item Removed From Cart", true);
	    return new ResponseEntity<>(res, HttpStatus.ACCEPTED);
	}
	
	@PutMapping("/{cartItemId}")
	public ResponseEntity<CartItem> updateCartItemHandler(
	        @PathVariable Long cartItemId,
	        @RequestBody CartItem cartItem
	) throws CartitemException, UserException {

	    Authentication auth = SecurityContextHolder.getContext().getAuthentication();
	    String email = auth.getName();

	    User user = userService.findUserByEmail(email);

	    CartItem updatedCartItem =
	            cartItemService.updateCartItem(user.getId(), cartItemId, cartItem);

	    return new ResponseEntity<>(updatedCartItem, HttpStatus.ACCEPTED);
	}


}

