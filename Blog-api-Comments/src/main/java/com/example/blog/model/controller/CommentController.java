package com.example.blog.model.controller;

import com.example.blog.model.dto.comment.CommentRequestDto;
import com.example.blog.model.dto.comment.CommentResponseDto;
import com.example.blog.model.service.CommentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comment")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping
    public ResponseEntity<List<CommentResponseDto>> getAllComments() {
        List<CommentResponseDto> comments = commentService.getAllComments();
        return ResponseEntity.ok(comments);
    }

    // Buscar comentários pelo ID do POST
    @GetMapping("/post/{postId}")
    public ResponseEntity<List<CommentResponseDto>> getByPostId(@PathVariable Long postId) {
        List<CommentResponseDto> comments = commentService.getCommentByid(postId);
        return ResponseEntity.ok(comments);
    }

    @PostMapping
    public ResponseEntity<CommentResponseDto> createComment(
            @RequestBody CommentRequestDto dto,
            @RequestParam Long postId,
            @RequestParam Long userId
    ) {
        CommentResponseDto created = commentService.createComment(dto, userId, postId);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CommentResponseDto> updateComment(
            @RequestBody CommentRequestDto requestDto,
            @PathVariable Long id
    ) {
        CommentResponseDto updated = commentService.updateComment(id, requestDto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComment(@PathVariable Long id) {
        commentService.deleteComment(id);
        return ResponseEntity.noContent().build();
    }
}
