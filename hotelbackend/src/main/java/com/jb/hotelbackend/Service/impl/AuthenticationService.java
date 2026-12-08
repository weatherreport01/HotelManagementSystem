package com.jb.hotelbackend.Service.impl;

import com.jb.hotelbackend.Dto.RegisterRequest;
import com.jb.hotelbackend.Dto.UserDto;
import com.jb.hotelbackend.Entity.UserEntity;
import com.jb.hotelbackend.Entity.UserRole;
import com.jb.hotelbackend.Repository.UserRepository;
import com.jb.hotelbackend.Service.IAuthenticationService;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.LocalDateTime;
import java.util.Date;


@Service
public class AuthenticationService implements IAuthenticationService {

    private final AuthenticationManager AUTHENTICATION_MANAGER;
    private final UserDetailsService USER_DETAILS_SERVICE;
    private final PasswordEncoder PASSWORD_ENCODER;
    private final UserRepository USER_REPOSITORY;
    @Value("${jwt.secret}")
    private String secretKey;

    private final Long JWT_EXPIRY_MS = 86400000L; // hard coded as 24hrs

    @Autowired
    public AuthenticationService(AuthenticationManager AUTHENTICATION_MANAGER, UserDetailsService USER_DETAILS_SERVICE, UserRepository USER_REPOSITORY) {
        this.AUTHENTICATION_MANAGER = AUTHENTICATION_MANAGER;
        this.USER_DETAILS_SERVICE = USER_DETAILS_SERVICE;
        this.PASSWORD_ENCODER = new BCryptPasswordEncoder();
        this.USER_REPOSITORY = USER_REPOSITORY;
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

    @Override
    public UserDto register(RegisterRequest registerRequest) {
        if (USER_REPOSITORY.findByEmail(registerRequest.getEmail()).isPresent()){
            throw new IllegalArgumentException("Email already exists");
        }
        UserEntity userEntity = new UserEntity();
        userEntity.setName(registerRequest.getName());
        userEntity.setRole(UserRole.CUSTOMER);
        userEntity.setEmail(registerRequest.getEmail());
        userEntity.setAccountCreationDate(LocalDateTime.now());
        userEntity.setPassword(PASSWORD_ENCODER.encode(registerRequest.getPassword()));
        UserEntity savedUser = USER_REPOSITORY.save(userEntity);

        return entityToDto(savedUser);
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

    private UserDto entityToDto(UserEntity userEntity){
        UserDto userDto = new UserDto();
        userDto.setUserId(userEntity.getUserId());
        userDto.setEmail(userEntity.getEmail());
        userDto.setName(userEntity.getName());
        userDto.setRole(userEntity.getRole().name());
        return userDto;
    }
}
