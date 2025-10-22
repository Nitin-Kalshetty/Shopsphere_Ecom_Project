package com.rocker.users.configs;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.rocker.users.models.User;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

	@Value("${jwt.secretkey}")
	private String SECRET_KEY;
	
	@Value("${jwt.expiration.time}")
	private Short expirationTime;
	
	private SecretKey getSecretKey() {
		return Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));
	}
		
	
	public String generateAccessToken(User user) {
		return Jwts.builder()
					.setSubject(user.getUsername())
					.claim("userId", user.getUserId())
					.setIssuedAt(new Date())
					.setExpiration(new Date(System.currentTimeMillis()+(1000*60*expirationTime)))
					.signWith(getSecretKey(), SignatureAlgorithm.HS256)
					.compact();
	}
	
	public String getUsernameFromToken(String token) {
		return Jwts.parserBuilder()
				.setSigningKey(getSecretKey())
				.build()
				.parseClaimsJws(token)
				.getBody()
				.getSubject();
		
	}
	
	
}
