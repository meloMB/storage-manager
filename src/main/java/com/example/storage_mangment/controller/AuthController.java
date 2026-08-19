package com.example.storage_mangment.controller;


import com.example.storage_mangment.dto.AuthRequest;
import com.example.storage_mangment.dto.AuthResponce;
import com.example.storage_mangment.dto.RegisterRequest;
import com.example.storage_mangment.exception.UserExistException;
import com.example.storage_mangment.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.websocket.Endpoint;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/auth")
@Tag(name = "Auth", description = "Endpoints for login and register")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    @Operation(summary = "Register new user", description = "Create account with USER role and give jwt token")
    public ResponseEntity<AuthResponce> register(@Valid @RequestBody RegisterRequest request) throws UserExistException{
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponce> login(@Valid @RequestBody AuthRequest request) throws UserExistException{
        return ResponseEntity.ok(authService.login(request));
    }

}
