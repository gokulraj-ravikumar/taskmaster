package com.gokul.taskmaster.service;

import com.gokul.taskmaster.config.JwtUtil;
import com.gokul.taskmaster.dto.UserLoginDto;
import com.gokul.taskmaster.dto.UserProfileDto;
import com.gokul.taskmaster.dto.UserRegistrationDto;
import com.gokul.taskmaster.entity.User;
import com.gokul.taskmaster.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public void registerUser(UserRegistrationDto dto) {
        if (userRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setEmail(dto.getEmail());
        user.setName(dto.getName());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        userRepository.save(user);

    }

    public String loginUser(UserLoginDto dto) {
        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        return jwtUtil.generateToken(user.getEmail());
    }

    public UserProfileDto getUserProfile() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserProfileDto profile = new UserProfileDto();
        profile.setName(user.getName());
        profile.setEmail(user.getEmail());
        return profile;
    }

    public UserProfileDto updateUserProfile(UserProfileDto dto) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setName(dto.getName());
        User updatedUser = userRepository.save(user);

        UserProfileDto profile = new UserProfileDto();
        profile.setName(updatedUser.getName());
        profile.setEmail(updatedUser.getEmail());
        return profile;
    }
}
