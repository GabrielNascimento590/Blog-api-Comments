package com.example.blog.model.mapper;

import com.example.blog.model.dto.post.PostRequestDto;
import com.example.blog.model.dto.post.PostResponseDto;
import com.example.blog.model.model.Post;
import com.example.blog.model.model.User;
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

