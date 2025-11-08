package com.example.Blog.api.Comments.mapper;

import com.example.Blog.api.Comments.dto.comment.CommentRequestDto;
import com.example.Blog.api.Comments.dto.comment.CommentResponseDto;
import com.example.Blog.api.Comments.model.Comment;
import com.example.Blog.api.Comments.model.Post;
import com.example.Blog.api.Comments.model.User;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class CommentMapper {
    public Comment toEntity(CommentRequestDto dto, User author, Post post) {
        Comment comment = new Comment();
        BeanUtils.copyProperties(dto, comment);
        comment.setAuthor(author);
        comment.setPost(post);
        return comment;
    }

    public CommentResponseDto toResponse(Comment comment) {
        CommentResponseDto dto = new CommentResponseDto();
        dto.setId(comment.getId());
        dto.setContent(comment.getContent());
        dto.setAuthorUsername(comment.getAuthor().getUsername());
        dto.setPostId(comment.getPost().getId());
        dto.setCreatedAt(comment.getCreatedAt());
        return dto;
    }
}
