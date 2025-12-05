package com.sathya.spring.jwt.jwtutils;

import java.security.Key;
import java.util.Date;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

public class JwtUtils {
	
	private static final String SECRET = "12345678901234567890123456789012";
	
	public static final Key SECRET_KEY = Keys.hmacShaKeyFor(SECRET.getBytes());
 
    
    public static final  long EXPIRATION_TIME = 1000 * 60 * 60; // 1 HOUR
    
    	public static String generateToken(String username) {
    		 return Jwts.builder()
    				    .setSubject(username)
    				    .setIssuedAt(new Date())
    				    .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
    				    .signWith(SECRET_KEY, SignatureAlgorithm.HS256)
    				    .compact();
     	}

}
 