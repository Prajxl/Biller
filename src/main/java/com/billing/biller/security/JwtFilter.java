package com.billing.biller.security;

import java.io.IOException;
import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.billing.biller.entity.Shop;
import com.billing.biller.repository.ShopRepository;
import com.billing.biller.service.JwtService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {
	
	private final JwtService jwtService;
	private final ShopRepository shopRepository;
	
	
	@Override
	protected void doFilterInternal(HttpServletRequest request , 
			                        HttpServletResponse response,
			                        FilterChain filterChain) throws ServletException , IOException
	{
	
		// 1 . Read Authorization Header
		String authHeader = request.getHeader("Authorization");
		//2 Check  whether Bearer token exists
		
		if(authHeader == null || !authHeader.startsWith("Bearer "))
		{
			filterChain.doFilter(request, response);
			return;
		}
		// 3 . Extract token
		
		String token = authHeader.substring(7);
		
		try {
			// 4. validate token
			if(jwtService.isTokenValid(token))
			{
				// 5. extract the shop id
				Long shopId =Long.parseLong(jwtService.extractShopId(token));
				
				// 6 Find Shop in data base
				
				Shop shop = shopRepository.findById(shopId).orElse(null);
				
				if(shop!=null && SecurityContextHolder.getContext()
						.getAuthentication()==null)
				{
					// 7. create authenticated user
					
					UsernamePasswordAuthenticationToken authentication = 
							new UsernamePasswordAuthenticationToken(shop, null,List.of());
					
					authentication.setDetails(new WebAuthenticationDetailsSource()
							.buildDetails(request));
					
					// 8. Store authentication in Security Context
					
					SecurityContextHolder.getContext()
					.setAuthentication(authentication);
				}
			}
		}catch(RuntimeException ex)
		{
			// Invalid token : Leave Request unauthenticated
			SecurityContextHolder.clearContext();
		}
		// 9 . continue request processing
		

		filterChain.doFilter(request, response);
	}
}
