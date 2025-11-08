package com.example.Blog.api.Comments.dto.post;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class PostRequestDto {
    private String tittle;
    private String content;
    private Long authorid;
}
