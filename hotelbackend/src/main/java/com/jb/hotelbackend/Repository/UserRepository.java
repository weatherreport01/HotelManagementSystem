package com.jb.hotelbackend.Repository;

import com.jb.hotelbackend.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<UserEntity, UUID> {

    UserEntity findByEmail(String email);
    Boolean existsByEmail(String email);
}
