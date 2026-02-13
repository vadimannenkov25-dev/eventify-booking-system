package com.eventify.backend.service.impl;

import com.eventify.backend.dto.auth.AuthResponseDto;
import com.eventify.backend.dto.auth.LoginRequestDto;
import com.eventify.backend.dto.auth.RegisterRequestDto;
import com.eventify.backend.dto.other.Role;
import com.eventify.backend.entity.UserEntity;
import com.eventify.backend.handler.exception.auth.InvalidCredentialsException;
import com.eventify.backend.handler.exception.auth.UserAlreadyExistsException;
import com.eventify.backend.handler.exception.auth.UserNotFoundException;
import com.eventify.backend.repository.UserRepository;
import com.eventify.backend.security.jwt.JwtService;
import com.eventify.backend.security.principal.UserPrincipal;
import com.eventify.backend.service.AuthService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Override
    public AuthResponseDto register(RegisterRequestDto request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException();
        }

        UserEntity user = new UserEntity();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.USER);

        userRepository.save(user);

        UserPrincipal principal = new UserPrincipal(
                user.getId(),
                user.getEmail(),
                user.getPassword(),
                user.getRole()
        );

        return new AuthResponseDto(
                jwtService.generateToken(principal),
                user.getRole()
        );
    }

    @Override
    public AuthResponseDto login(LoginRequestDto request) {

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getEmail(),
                            request.getPassword()
                    )
            );
        } catch (AuthenticationException e) {
            throw new InvalidCredentialsException();
        }

        UserEntity user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(UserNotFoundException::new);

        UserPrincipal principal = new UserPrincipal(
                user.getId(),
                user.getEmail(),
                user.getPassword(),
                user.getRole()
        );

        return new AuthResponseDto(
                jwtService.generateToken(principal),
                user.getRole()
        );
    }
}
