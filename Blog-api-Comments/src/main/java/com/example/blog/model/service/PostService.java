package com.example.blog.model.service;

import com.example.blog.model.dto.post.PostRequestDto;
import com.example.blog.model.dto.post.PostResponseDto;
import com.example.blog.model.mapper.PostMapper;
import com.example.blog.model.model.Post;
import com.example.blog.model.model.User;
import com.example.blog.model.repository.PostRepository;
import com.example.blog.model.repository.UserRepository;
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

    public PostResponseDto getbyId(Long id) {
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

    public PostResponseDto updatePost(Long id, PostRequestDto requestDto) {
        Post post = postRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Usuario não encontrado"));
        post.setTitle(requestDto.getTittle());
        post.setContent(requestDto.getContent());

        Post updated=postRepository.save(post);
        return postMapper.toResponse(updated);
    }

    public void deletepost(Long id) {
        if (!postRepository.existsById(id)) {
            throw new RuntimeException("Usuario não encontrado");
        }
        postRepository.deleteById(id);
    }





}
