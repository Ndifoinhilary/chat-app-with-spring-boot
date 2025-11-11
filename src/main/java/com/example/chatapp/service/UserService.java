package com.example.chatapp.service;


import com.example.chatapp.dto.UserResponse;
import com.example.chatapp.repository.UserMapper;
import com.example.chatapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public List<UserResponse>  getAllUsers(Authentication authentication) {
        return userRepository.findAllUsersExceptSelf(authentication.getName())
                .stream().map(userMapper::touserResponse).toList();
    }
}
