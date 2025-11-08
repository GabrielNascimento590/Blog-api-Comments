package com.example.Blog.api.Comments.dto.user;

import com.example.Blog.api.Comments.model.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserResponseDto {
    private Long id;
    private String username;
    private String email;
    private Role role;
}
