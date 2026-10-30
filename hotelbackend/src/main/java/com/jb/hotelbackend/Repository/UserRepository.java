package com.jb.hotelbackend.Repository;

import com.jb.hotelbackend.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

}
