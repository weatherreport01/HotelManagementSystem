package com.jb.hotelbackend.Service;

import com.jb.hotelbackend.Dto.RegisterRequest;
import com.jb.hotelbackend.Dto.UserDto;
import org.springframework.security.core.userdetails.UserDetails;

public interface IAuthenticationService {
    UserDetails authenticate(String email, String password);
    String generateToken(UserDetails userDetails);
    UserDetails validateToken(String token);
    UserDto register(RegisterRequest registerRequest);
}
