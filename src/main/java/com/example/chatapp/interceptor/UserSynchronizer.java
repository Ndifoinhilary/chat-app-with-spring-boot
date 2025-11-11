package com.example.chatapp.interceptor;

import com.example.chatapp.entity.User;
import com.example.chatapp.repository.UserMapper;
import com.example.chatapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserSynchronizer {

    private final UserRepository userRepository;

    private final UserMapper userMapper;

    public void synchronizewithIdp(Jwt token) {
        log.info("Synchronizing user with idp");

        getUserEmail(token).ifPresent(
                useremail -> {
                    log.info("User email is {}", useremail);
                    // Optional<User> optUser = userRepository.findByEmail(useremail);
                    User user = userMapper.fromTokenAttributes(token.getClaims());
                    userRepository.save(user);
                }
        );


    }


    private Optional<String> getUserEmail(Jwt token) {
        Map<String, Object> claims = token.getClaims();
        if (claims.containsKey("email")) {
            return Optional.ofNullable(claims.get("email").toString());
        }
        return Optional.empty();
    }


}
