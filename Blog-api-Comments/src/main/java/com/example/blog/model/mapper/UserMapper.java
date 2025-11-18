package com.example.blog.model.mapper;

import com.example.blog.model.dto.user.UserRequestDto;
import com.example.blog.model.dto.user.UserResponseDto;
import com.example.blog.model.model.User;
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
