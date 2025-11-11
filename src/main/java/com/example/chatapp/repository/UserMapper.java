package com.example.chatapp.repository;

import com.example.chatapp.dto.UserResponse;
import com.example.chatapp.entity.User;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
public class UserMapper {
    public User fromTokenAttributes(Map<String, Object> claims) {
        User user = new User();
        if (claims.containsKey("sub")) {
            user.setId((String) claims.get("sub"));
        }
        if (claims.containsKey("given_name")) {
            user.setEmail((String) claims.get("given_name"));
        } else if (claims.containsKey("nickname")) {
            user.setFirstName((String) claims.get("nickname"));
        }
        if (claims.containsKey("family_name")) {
            user.setLastName((String) claims.get("family_name"));
        }

        user.setLastSeen(LocalDateTime.now());


        return user;
    }

    public UserResponse touserResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .lastSeen(user.getLastSeen())
                .isOnline(user.isOnline())
                .build();
    }
}
