package ru.laker.security.model.dto;

public record AuthResponse(String token,
                           String refreshToken) {
}
