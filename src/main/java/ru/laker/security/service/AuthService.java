package ru.laker.security.service;

import ru.laker.security.model.dto.AuthResponse;
import ru.laker.security.model.dto.UserDto;
import ru.laker.security.model.dto.request.AuthRequest;
import ru.laker.security.model.dto.request.RegisterRequest;

public interface AuthService {
    AuthResponse register(RegisterRequest request);

    AuthResponse login(AuthRequest request);

    UserDto getUser(String username);

    void unlockAccount(String username);
}
