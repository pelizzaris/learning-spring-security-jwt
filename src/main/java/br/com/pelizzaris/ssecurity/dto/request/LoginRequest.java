package br.com.pelizzaris.ssecurity.dto.request;

import jakarta.validation.constraints.NotEmpty;

public record LoginRequest(
        @NotEmpty(message = "E-mail required!")
        String email,
        @NotEmpty(message = "Password required!")
        String password
) {}
