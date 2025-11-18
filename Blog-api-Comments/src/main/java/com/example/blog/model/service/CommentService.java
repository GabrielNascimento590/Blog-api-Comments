package com.example.blog.model.service;

import com.example.blog.model.dto.comment.CommentRequestDto;
import com.example.blog.model.dto.comment.CommentResponseDto;
import com.example.blog.model.mapper.CommentMapper;
import com.example.blog.model.model.Comment;
import com.example.blog.model.model.Post;
import com.example.blog.model.model.User;
import com.example.blog.model.repository.CommentRepository;
import com.example.blog.model.repository.PostRepository;
import com.example.blog.model.repository.UserRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service

public class CommentService {
    private final CommentRepository commentRepository;
    private final CommentMapper commentMapper;
    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public CommentService(CommentRepository commentRepository, CommentMapper commentMapper, UserRepository userRepository, PostRepository postRepository) {
        this.commentMapper = commentMapper;
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    public List<CommentResponseDto> getAllComments() {
        return commentRepository.findAll()
                .stream()
                .map(commentMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<CommentResponseDto> getCommentByid(Long postId) {
        return commentRepository.findByPostId(postId)
                .stream()
                .map(commentMapper::toResponse)
                .collect(Collectors.toList());
    }

    public CommentResponseDto createComment(CommentRequestDto requestDto, Long userId, Long postId) {
        User author = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post não encontrado"));
        Comment comment = commentMapper.toEntity(requestDto, author, post);
        Comment saved = commentRepository.save(comment);
        return commentMapper.toResponse(saved);
    }

    public void deleteComment(Long commentId) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Comentário não encontrado"));
        commentRepository.delete(comment);
    }

    public CommentResponseDto updateComment(Long id, CommentRequestDto requestDto) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comentário não encontrado"));

        comment.setContent(requestDto.getContent());
        Comment updated = commentRepository.save(comment);
        return commentMapper.toResponse(updated);
    }

}

