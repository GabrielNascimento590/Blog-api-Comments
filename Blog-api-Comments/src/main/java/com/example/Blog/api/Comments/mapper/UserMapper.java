package com.example.Blog.api.Comments.mapper;

import com.example.Blog.api.Comments.dto.user.UserRequestDto;
import com.example.Blog.api.Comments.dto.user.UserResponseDto;
import com.example.Blog.api.Comments.model.User;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public User toentity(UserRequestDto dto) {
        User user=new User();
        BeanUtils.copyProperties(dto,user);
        return user;
    }

    public UserResponseDto toresponse(User user) {
        UserResponseDto dto=new UserResponseDto();
        BeanUtils.copyProperties(user,dto);
        return dto;
    }

}
