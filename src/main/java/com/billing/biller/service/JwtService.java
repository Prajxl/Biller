package com.billing.biller.service;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.billing.biller.entity.Shop;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
	
	private final SecretKey key;
	private final  long expirationMs;
	
	public JwtService(@Value("${app.jwt.secret}")String secret,
			          @Value("${app.jwt.expiration-ms}")long expirationMs)
	{
		this.key= Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
		this.expirationMs=expirationMs;
	}
	
	// Generating the jwt
	
	public String generateToken(Shop shop)
	{
		Date now = new Date();
		return Jwts.builder()
				.subject(shop.getId().toString())
				.claim("email", shop.getEmail())
				.claim("shopName", shop.getShopName())
				.issuedAt(now)
				.expiration(new Date(now.getTime()+expirationMs))
				.signWith(key)
				.compact();
	}
	
	// extract shop id from the token
	public String extractShopId(String token)
	{
		return parseClaims(token).getSubject();
	}
	// validate the token
	
	public boolean isTokenValid(String token)
	{
		try {
			parseClaims(token);
			return true;
		}catch (JwtException | IllegalArgumentException e) {
			return false;
		}
	}
	
	
	
	
	
	// parse Jwt Claims
	
	private Claims parseClaims(String token)
	{
		return Jwts.parser()
				.verifyWith(key)
				.build()
				.parseSignedClaims(token)
				.getPayload();
				
	}

}
