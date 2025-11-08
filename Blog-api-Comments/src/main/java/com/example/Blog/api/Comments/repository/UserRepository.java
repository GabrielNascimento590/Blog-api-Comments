package com.example.Blog.api.Comments.repository;

import com.example.Blog.api.Comments.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
   Optional<User> findByuser(String User);
}

