package com.eventify.backend.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class RegisterRequestDto {
    @Email(message = "Должен быть валидным email адресом")
    @NotBlank
    private String email;

    @NotBlank
    @Size(min = 8, message = "Пароль должен быть не менее 8 символов")
    private String password;
}
