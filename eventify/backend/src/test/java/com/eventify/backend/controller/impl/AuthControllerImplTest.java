package com.eventify.backend.controller.impl;

import com.eventify.backend.dto.auth.AuthResponseDto;
import com.eventify.backend.dto.auth.LoginRequestDto;
import com.eventify.backend.dto.auth.RegisterRequestDto;
import com.eventify.backend.service.AuthService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("AuthControllerImpl Unit Tests")
class AuthControllerImplTest {

    @Mock
    private AuthService authService;

    @InjectMocks
    private AuthControllerImpl authController;

    private RegisterRequestDto registerRequest;
    private LoginRequestDto loginRequest;
    private AuthResponseDto authResponse;

    @BeforeEach
    void setUp() {
        registerRequest = RegisterRequestDto.builder()
                .email("testUser")
                .password("password123")
                .build();

        loginRequest = LoginRequestDto.builder()
                .email("testUser")
                .password("password123")
                .build();

        authResponse = AuthResponseDto.builder()
                .token("jwt-token")
                .build();
    }

    @Test
    void register_ShouldReturnCreatedResponse() {
        when(authService.register(registerRequest))
                .thenReturn(authResponse);

        ResponseEntity<AuthResponseDto> response =
                authController.register(registerRequest);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(authResponse, response.getBody());

        verify(authService).register(registerRequest);
    }

    @Test
    void login_ShouldReturnOkResponse() {
        when(authService.login(loginRequest))
                .thenReturn(authResponse);

        ResponseEntity<AuthResponseDto> response =
                authController.login(loginRequest);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(authResponse, response.getBody());

        verify(authService).login(loginRequest);
    }
}