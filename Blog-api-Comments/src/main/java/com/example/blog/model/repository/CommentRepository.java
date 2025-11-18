package com.example.blog.model.repository;

import com.example.blog.model.model.Comment;
import com.example.blog.model.model.Post;
import com.example.blog.model.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByPost(Post post);

    List<Comment> findByUser(User user);

    List<Comment> findByPostOrderByCreatedAtDesc(Post post);

    List<Comment> findByPostId(Long postId);

}
