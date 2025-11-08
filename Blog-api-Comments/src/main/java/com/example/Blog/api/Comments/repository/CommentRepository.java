package com.example.Blog.api.Comments.repository;

import com.example.Blog.api.Comments.model.Comment;
import com.example.Blog.api.Comments.model.Post;
import com.example.Blog.api.Comments.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByPost(Post post);

    List<Comment> findByUser(User user);

    List<Comment> findByPostOrderByCreatedAtDesc(Post post);
}
