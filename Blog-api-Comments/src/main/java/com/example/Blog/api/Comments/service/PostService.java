package com.example.Blog.api.Comments.service;

import com.example.Blog.api.Comments.dto.post.PostRequestDto;
import com.example.Blog.api.Comments.dto.post.PostResponseDto;
import com.example.Blog.api.Comments.dto.user.UserResponseDto;
import com.example.Blog.api.Comments.mapper.PostMapper;
import com.example.Blog.api.Comments.model.Post;
import com.example.Blog.api.Comments.model.User;
import com.example.Blog.api.Comments.repository.PostRepository;
import com.example.Blog.api.Comments.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostService {
    private final UserRepository userRepository;
    private final PostMapper postMapper;
    private final PostRepository postRepository;

    public PostService(UserRepository userRepository, PostMapper postMapper, PostRepository postRepository) {
        this.postMapper = postMapper;
        this.postRepository = postRepository;
        this.userRepository = userRepository;

    }

    public List<PostResponseDto> getAll() {
        return postRepository.findAll()
                .stream()
                .map(postMapper::toResponse)
                .collect(Collectors.toList());
    }

    public PostResponseDto getAllbyId(Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post não encontrado"));
        return postMapper.toResponse(post);
    }

    public PostResponseDto createpost(PostRequestDto requestDto, Long userId) {
        User author = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuario não encontrado"));
        Post post = postMapper.toEntity(requestDto, author);
        post.setAuthor(author);
        Post saved =postRepository.save(post);
        return postMapper.toResponse(saved);
    }





}
