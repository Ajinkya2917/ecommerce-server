package com.org.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.org.ecommerce.entity.Cart;
import com.org.ecommerce.entity.CartItem;
import com.org.ecommerce.entity.Product;

public interface CartItemRepository extends JpaRepository<CartItem,Long> {
	
	@Query("SELECT ci From CartItem ci Where ci.cart=:cart And ci.product=:product And ci.size=:size And ci.userId=:userId" )
	public CartItem isCartItemExist(@Param("cart") Cart cart,@Param("product")Product product,@Param("size")String size,
			@Param("userId")Long userId);

}
