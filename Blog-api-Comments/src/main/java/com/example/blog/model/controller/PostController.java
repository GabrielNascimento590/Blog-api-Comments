package com.example.blog.model.controller;

import com.example.blog.model.dto.post.PostRequestDto;
import com.example.blog.model.dto.post.PostResponseDto;
import com.example.blog.model.service.PostService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {
    private final PostService postService;

    public PostController(PostService postService) {
        this.postService=postService;
    }
    @GetMapping
    public ResponseEntity<List<PostResponseDto>> getAllPost () {
        List<PostResponseDto> post =postService.getAll();
        return ResponseEntity.ok(post);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PostResponseDto> getByid(@PathVariable Long id) {
        PostResponseDto post = postService.getbyId(id);
        return ResponseEntity.ok(post);
    }

    @PostMapping
    public ResponseEntity<PostResponseDto> createPost(@RequestBody PostRequestDto requestDto, @RequestParam Long userId) {
        PostResponseDto created = postService.createpost(requestDto, userId);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PostResponseDto> updatepost(@RequestBody PostRequestDto requestDto, @PathVariable Long id) {
        PostResponseDto updated = postService.updatePost(id,requestDto);
        return ResponseEntity.ok(updated);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletepost(@PathVariable Long id) {
        postService.deletepost(id);
        return ResponseEntity.noContent().build();


    }

}
