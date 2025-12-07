package com.rakesh.todo_list.controller;

import com.rakesh.todo_list.dto.request.LoginRequest;
import com.rakesh.todo_list.dto.request.RegisterRequest;
import com.rakesh.todo_list.dto.response.AuthResponse;
import com.rakesh.todo_list.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService){
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request){
        String token = authService.register(request);

        return ResponseEntity.status(201).body(new AuthResponse(token));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request){
        String token = authService.login(request);
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @GetMapping("/me")
    public String me() {
        var auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) {
            return "No authentication";
        }
        return "Principal: " + auth.getPrincipal() + ", Authenticated: " + auth.isAuthenticated();
    }
}
