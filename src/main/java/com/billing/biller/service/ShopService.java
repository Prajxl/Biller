package com.billing.biller.service;



import java.nio.charset.StandardCharsets;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.billing.biller.dto.request.LoginRequest;
import com.billing.biller.dto.request.ShopRegistrationRequest;
import com.billing.biller.dto.response.LoginResponse;
import com.billing.biller.dto.response.ShopResponse;
import com.billing.biller.entity.Shop;
import com.billing.biller.repository.ShopRepository;

import jakarta.transaction.Transactional;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ShopService {

	private final ShopRepository shopRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtService jwtService;
	
	@Transactional
	public ShopResponse registerShop(ShopRegistrationRequest request)
	{
		String email=request.getEmail().trim().toLowerCase();
		String prefixCode = request.getPrefixCode().trim().toUpperCase();
		
		// Checking the duplicate email
		
		if(shopRepository.existsByEmail(email))
		{
			throw new IllegalArgumentException("Email already exists");
		}
		
		// checking duplicate prefix code
		if(shopRepository.existsByPrefixCode(prefixCode))
		{
			throw new IllegalArgumentException("Prefix code is already taken");
		}
		
		int passwordBytes = request.getPassword()
				.getBytes(StandardCharsets.UTF_8).length;
		
		if(passwordBytes>72)
		{
			throw new IllegalArgumentException("Password should not be exceed 72 UTF-8 bytes");
		}
		
		// converting the request Dto into entity
		
		Shop shop =Shop.builder()
				.shopName(request.getShopName().trim())
				.ownerName(request.getOwnerName().trim())
				.email(email)
				.password(passwordEncoder.encode(request.getPassword()))
				.prefixCode(prefixCode)
				.build();
		
		// save shop in db
		
		Shop savedShop = shopRepository.save(shop);
		
		// convert the entity into response DTO
		
		return ShopResponse.builder()
				.id(savedShop.getId())
				.shopName(savedShop.getShopName())
				.ownerName(savedShop.getOwnerName())
				.email(savedShop.getEmail())
				.prefixCode(savedShop.getPrefixCode())
				.createdAt(savedShop.getCreatedAt())
				.build();
				
	}
	
	public LoginResponse login(LoginRequest request)
	{
		//1 find shop using email
		Shop shop = shopRepository.findByEmail(request.getEmail().trim().toLowerCase())
				.orElseThrow(()->
				new IllegalArgumentException("Invalid Email or password"));
		
		//2 verify password
		
		if(!passwordEncoder.matches(request.getPassword(), shop.getPassword()))
		{
			throw new IllegalArgumentException("Invalid email or password");
		}
		
		// 3. generate jwt
		
		String token = jwtService.generateToken(shop);
		
		// 4 . return login response
		
		return LoginResponse.builder()
				.token(token)
				.tokenType("Bearer")
				.shopId(shop.getId())
				.shopName(shop.getShopName())
				.email(shop.getEmail())
				.build();
	}
	
}
