package com.example.Blog.api.Comments.dto.comment;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class CommentRequestDto {
    private String content;
    private Long postId;
    private Long authorId;
}
