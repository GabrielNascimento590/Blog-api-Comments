package com.example.blog.model.repository;

import com.example.blog.model.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
   Optional<User> findByusername(String User);
}

