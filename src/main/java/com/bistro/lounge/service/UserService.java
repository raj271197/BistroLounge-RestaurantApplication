package com.bistro.lounge.service;

import com.bistro.lounge.model.AppUser;
import com.bistro.lounge.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Optional<AppUser> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public AppUser registerUser(String username, String rawPassword) {
        AppUser user = AppUser.builder()
                .username(username)
                .password(passwordEncoder.encode(rawPassword))
                .role("ROLE_USER")
                .enabled(true)
                .build();
        return userRepository.save(user);
    }

    public AppUser saveAdmin(String username, String rawPassword) {
        AppUser user = AppUser.builder()
                .username(username)
                .password(passwordEncoder.encode(rawPassword))
                .role("ROLE_ADMIN")
                .enabled(true)
                .build();
        return userRepository.save(user);
    }
}
