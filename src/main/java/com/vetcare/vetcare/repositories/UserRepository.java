package com.vetcare.vetcare.repositories;

import com.vetcare.vetcare.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}

