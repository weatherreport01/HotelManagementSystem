package com.jb.hotelbackend.Security;

import com.jb.hotelbackend.Entity.UserEntity;
import com.jb.hotelbackend.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository USER_REPOSITORY;

    @Autowired
    public CustomUserDetailsService(UserRepository USER_REPOSITORY) {
        this.USER_REPOSITORY = USER_REPOSITORY;
    }

    // Using email as username
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        UserEntity user = USER_REPOSITORY.findByEmail(email)
                .orElseThrow(()-> new UsernameNotFoundException("Username not found with email: " + email));

        return new CustomUserDetails(user);
    }


}
