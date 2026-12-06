package com.jb.hotelbackend.Controller;

import com.jb.hotelbackend.Dto.AuthDto;
import com.jb.hotelbackend.Dto.LoginRequest;
import com.jb.hotelbackend.Dto.RegisterRequest;
import com.jb.hotelbackend.Dto.UserDto;
import com.jb.hotelbackend.Service.IAuthenticationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/")
public class AuthController {
    private IAuthenticationService authenticationService;

    public AuthController(IAuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping("auth/login")
    public ResponseEntity<AuthDto> login(@RequestBody LoginRequest loginRequest){
        UserDetails userDetails = authenticationService.authenticate(
                loginRequest.getEmail(),
                loginRequest.getPassword()
        );

        String token = authenticationService.generateToken(userDetails);
        AuthDto response = new AuthDto();
        response.setToken(token);
        response.setExpiresIn(86400);
        return ResponseEntity.ok(response);
    }

    @PostMapping("auth/register")
    public ResponseEntity<UserDto> register(@RequestBody RegisterRequest registerRequest){
        UserDto userDto = authenticationService.register(registerRequest);
        return new ResponseEntity<UserDto>(userDto, HttpStatus.CREATED);
    }
}
