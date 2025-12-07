package com.rakesh.todo_list.service.Impl;

import com.rakesh.todo_list.dto.request.LoginRequest;
import com.rakesh.todo_list.dto.request.RegisterRequest;
import com.rakesh.todo_list.exception.ResourceNotFoundException;
import com.rakesh.todo_list.model.User;
import com.rakesh.todo_list.repository.UserRepository;
import com.rakesh.todo_list.security.JwtUtil;
import com.rakesh.todo_list.service.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    public AuthServiceImpl(UserRepository userRepository, JwtUtil jwtUtil, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public String register(RegisterRequest request) {
        // Check already existing email
        if (userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("Email already exists");
        }

        // Create user object
        User user = User.builder()
                .email(request.getEmail())
                .name(request.getName())
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .build();

        // Save the user to DB
        userRepository.save(user);

        // Generate a jwt token
        return jwtUtil.generateToken(user.getEmail());
    }

    @Override
    public String login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail()).orElseThrow(() ->
                new ResourceNotFoundException("Invalid credentials"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())){
            throw new RuntimeException("Invalid credentials");
        }

        return jwtUtil.generateToken(user.getEmail());
    }
}
