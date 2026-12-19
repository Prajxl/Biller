package com.billing.biller.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.billing.biller.dto.request.LoginRequest;
import com.billing.biller.dto.request.ShopRegistrationRequest;
import com.billing.biller.dto.response.LoginResponse;
import com.billing.biller.dto.response.ShopResponse;
import com.billing.biller.entity.Shop;
import com.billing.biller.service.ShopService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
	
	private final ShopService shopService;
	
	@PostMapping("/register")
	public ResponseEntity<ShopResponse> registerShop( @Valid @RequestBody ShopRegistrationRequest request)
	{
		ShopResponse response = shopService.registerShop(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	
	// sho login 
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request)
	{
		LoginResponse response = shopService.login(request);
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/me")
	public ResponseEntity<ShopResponse> getCurrentShop(
	        @AuthenticationPrincipal Shop shop) {


	    ShopResponse response = ShopResponse.builder()
	            .id(shop.getId())
	            .shopName(shop.getShopName())
	            .ownerName(shop.getOwnerName())
	            .email(shop.getEmail())
	            .prefixCode(shop.getPrefixCode())
	            .createdAt(shop.getCreatedAt())
	            .build();

	    return ResponseEntity.ok(response);
	}

}
