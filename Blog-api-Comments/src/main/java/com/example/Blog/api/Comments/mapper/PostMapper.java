package com.example.Blog.api.Comments.mapper;

import com.example.Blog.api.Comments.dto.post.PostRequestDto;
import com.example.Blog.api.Comments.dto.post.PostResponseDto;
import com.example.Blog.api.Comments.model.Post;
import com.example.Blog.api.Comments.model.User;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class PostMapper {

    public Post toEntity(PostRequestDto dto, User author) {
            Post post = new Post();
            BeanUtils.copyProperties(dto, post);
            post.setAuthor(author);
            return post;
        }

    public PostResponseDto toResponse(Post post) {
       PostResponseDto dto = new PostResponseDto();
            dto.setId(post.getId());
            dto.setTitle(post.getTitle());
            dto.setContent(post.getContent());
             dto.setAuthorUsername(post.getAuthor().getUsername());
            dto.setCreatedAt(post.getCreatedAt());
            return dto;
        }

    }

