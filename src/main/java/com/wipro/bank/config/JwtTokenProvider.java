package com.wipro.bank.config;

import java.security.Key;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.val;
@Component
public class JwtTokenProvider {

	@Value("${app.jwt-secret}")
	private String jwtsecret;
	@Value("${app.jwt-expiration}")
	private Long ExpirationDate; 
	
	
	public String generateToken(Authentication authentication) {
		String Username=authentication.getName();
		Date currentdate=new Date();
		Date expirydate=new Date(currentdate.getTime()+ExpirationDate);
		return Jwts.builder()
				.setSubject(Username)
				.setIssuedAt(currentdate)
				.setExpiration(expirydate)
				.signWith(key())
				.compact();
	}
	
	private Key key() {
		byte[] bytes=Decoders.BASE64.decode(jwtsecret);
		return Keys.hmacShaKeyFor(bytes);
	}
	public String getUserName(String token) {
		Claims claims=Jwts.parser().setSigningKey(key()).build().parseClaimsJws(token).getBody();
		return claims.getSubject();
	}
	
	public boolean validatetoken(String token) {
			Jwts.parser().setSigningKey(key()).build().parse(token);
			return true;
	}
}
