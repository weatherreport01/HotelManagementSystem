package com.jb.hotelbackend.Service.impl;

import com.jb.hotelbackend.Service.IAuthenticationService;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;


@Service
public class AuthenticationService implements IAuthenticationService {

    private final AuthenticationManager AUTHENTICATION_MANAGER;
    private final UserDetailsService USER_DETAILS_SERVICE;

    @Value("${jwt.secret}")
    private String secretKey;

    private final Long JWT_EXPIRY_MS = 86400000L; // hard coded as 24hrs


    public AuthenticationService(AuthenticationManager AUTHENTICATION_MANAGER, UserDetailsService USER_DETAILS_SERVICE) {
        this.AUTHENTICATION_MANAGER = AUTHENTICATION_MANAGER;
        this.USER_DETAILS_SERVICE = USER_DETAILS_SERVICE;
    }

    @Override
    public UserDetails authenticate(String email, String password) {
        AUTHENTICATION_MANAGER.authenticate(
                new UsernamePasswordAuthenticationToken(email,password)
        );
        return USER_DETAILS_SERVICE.loadUserByUsername(email);
    }

    @Override
    public String generateToken(UserDetails userDetails) {
        return Jwts.builder()
                .subject(userDetails.getUsername())
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()+ JWT_EXPIRY_MS))
                .signWith(getSigningKey())
                .compact();
    }

    @Override
    public UserDetails validateToken(String token) {
        String username = extractUsernameFromToken(token);
        return USER_DETAILS_SERVICE.loadUserByUsername(username);
    }

    private String extractUsernameFromToken(String token){
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    private SecretKey getSigningKey(){
        byte[] keyBytes = secretKey.getBytes();
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
