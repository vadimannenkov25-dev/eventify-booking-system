package com.eventify.backend.service;

import com.eventify.backend.dto.auth.AuthResponseDto;
import com.eventify.backend.dto.auth.LoginRequestDto;
import com.eventify.backend.dto.auth.RegisterRequestDto;

public interface AuthService {

    AuthResponseDto register(RegisterRequestDto request);

    AuthResponseDto login(LoginRequestDto request);
}
