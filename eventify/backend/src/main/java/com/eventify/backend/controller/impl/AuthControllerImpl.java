package com.eventify.backend.controller.impl;

import com.eventify.backend.controller.api.AuthController;
import com.eventify.backend.dto.auth.AuthResponseDto;
import com.eventify.backend.dto.auth.LoginRequestDto;
import com.eventify.backend.dto.auth.RegisterRequestDto;
import com.eventify.backend.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthControllerImpl implements AuthController {

    private final AuthService authService;

    @Override
    public ResponseEntity<AuthResponseDto> register(RegisterRequestDto request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(authService.register(request));
    }

    @Override
    public ResponseEntity<AuthResponseDto> login(LoginRequestDto request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
