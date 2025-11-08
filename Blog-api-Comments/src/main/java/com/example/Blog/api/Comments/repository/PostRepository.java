package com.example.Blog.api.Comments.repository;

import com.example.Blog.api.Comments.model.Post;
import com.example.Blog.api.Comments.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface  PostRepository extends JpaRepository<Post, Long> {

    List<Post> FindByAuthor(User author);

    List<Post> findByTitleContainingIgnoreCase(String title);
}
