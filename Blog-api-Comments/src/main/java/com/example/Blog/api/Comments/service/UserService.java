package com.example.Blog.api.Comments.service;

import com.example.Blog.api.Comments.dto.user.UserRequestDto;
import com.example.Blog.api.Comments.dto.user.UserResponseDto;
import com.example.Blog.api.Comments.mapper.UserMapper;
import com.example.Blog.api.Comments.model.User;
import com.example.Blog.api.Comments.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.userMapper = userMapper;
    }

    public UserResponseDto register(UserRequestDto requestDto) {
        User user = userMapper.toentity(requestDto);
        user.setPassword(passwordEncoder.encode(requestDto.getPassword()));
        User savedUser = userRepository.save(user);
        return userMapper.toresponse(savedUser);

    }

    // READ
    public List<UserResponseDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toresponse)
                .collect(Collectors.toList());
    }

    // READ by ID
    public UserResponseDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        return userMapper.toresponse(user);
    }

    // UPDATE
    public UserResponseDto updateUser(Long id, UserRequestDto requestDto) {
        User existing = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        existing.setUsername(requestDto.getUsername());
        existing.setEmail(requestDto.getEmail());
        existing.setPassword(passwordEncoder.encode(requestDto.getPassword()));

        User updated = userRepository.save(existing);
        return userMapper.toresponse(updated);
    }

    // DELETE
    public void deleteUser(Long id) {
        userRepository.deleteById(id);

    }

}



