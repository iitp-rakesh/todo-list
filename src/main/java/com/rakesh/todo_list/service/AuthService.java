package com.rakesh.todo_list.service;

import com.rakesh.todo_list.dto.request.LoginRequest;
import com.rakesh.todo_list.dto.request.RegisterRequest;
import org.springframework.stereotype.Service;

public interface AuthService {
    String register(RegisterRequest request);
    String login(LoginRequest request);
}
