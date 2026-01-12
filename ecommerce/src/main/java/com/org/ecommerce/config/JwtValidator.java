package com.org.ecommerce.config;

import java.io.IOException;
import java.util.List;

import javax.crypto.SecretKey;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class JwtValidator extends OncePerRequestFilter {
	@Override
	protected void doFilterInternal(HttpServletRequest request,
	                                HttpServletResponse response,
	                                FilterChain filterChain)
	        throws ServletException, IOException {

	    String header = request.getHeader(JwtConstant.JWT_HEADER);

	    if (header != null && header.startsWith("Bearer ")) {

	        String jwt = header.substring(7);

	        try {
	            SecretKey key = Keys.hmacShaKeyFor(
	                JwtConstant.SECRET_KEY.getBytes()
	            );

	            Claims claims = Jwts.parserBuilder()
	                    .setSigningKey(key)
	                    .build()
	                    .parseClaimsJws(jwt)   // ✅ correct
	                    .getBody();

	            String email = claims.get("email", String.class);
	            String authorities = claims.get("authorities", String.class);

	            List<GrantedAuthority> auths =
	                    AuthorityUtils.commaSeparatedStringToAuthorityList(authorities);

	            UsernamePasswordAuthenticationToken authentication =
	                    new UsernamePasswordAuthenticationToken(email, null, auths);

	            authentication.setDetails(
	                    new WebAuthenticationDetailsSource().buildDetails(request)
	            );

	            SecurityContextHolder.getContext()
	                    .setAuthentication(authentication);

	        } catch (Exception e) {
	            SecurityContextHolder.clearContext();
	            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
	            return;
	        }
	    }

	    filterChain.doFilter(request, response);
	}

}


//@Override
//protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
//		throws ServletException, IOException {
//
//	String jwt = request.getHeader(JwtConstant.JWT_HEADER);
//
////    if (authHeader != null && authHeader.startsWith("Bearer ")) {
////        String jwt = authHeader.substring(7);
////
////        // TODO: validate token and extract username
////        // Example:
////        // String username = jwtService.extractUsername(jwt);
////
////        // if valid token:
////        // UsernamePasswordAuthenticationToken auth =
////        //        new UsernamePasswordAuthenticationToken(username, null, authorities);
////        // SecurityContextHolder.getContext().setAuthentication(auth);
////    }
//
//	if (jwt != null) {
//		jwt = jwt.substring(7);
//		try {
//			SecretKey key = Keys.hmacShaKeyFor(JwtConstant.SECRET_KEY.getBytes());
//			Claims claims = Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(jwt).getBody();
//
//			String email = String.valueOf(claims.get("email"));
//			String authorities = String.valueOf(claims.get("authorities"));
//
//			List<GrantedAuthority> auths = AuthorityUtils.commaSeparatedStringToAuthorityList(authorities);
//			Authentication authentication = new UsernamePasswordAuthenticationToken(email, null, auths);
//
//			SecurityContextHolder.getContext().setAuthentication(authentication);
//
//		} catch (Exception e) {
//			// TODO: handle exception
//			throw new BadCredentialsException("invalid Token From JWT validator....!");
//		}
//	}
//
//	filterChain.doFilter(request, response);
//}
