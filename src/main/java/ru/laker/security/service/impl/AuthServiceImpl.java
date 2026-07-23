package ru.laker.security.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ru.laker.security.model.User;
import ru.laker.security.model.dto.AuthResponse;
import ru.laker.security.model.dto.UserDto;
import ru.laker.security.model.dto.request.AuthRequest;
import ru.laker.security.model.dto.request.RegisterRequest;
import ru.laker.security.repository.UserRepository;
import ru.laker.security.service.AuthService;
import ru.laker.util.exception.LockedAccountException;
import ru.laker.util.exception.UserNotFoundException;
import ru.laker.util.security.JwtUtils;

import java.util.HashMap;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final AuthenticationManager authenticationManager;

    private static final int MAX_FAILED_LOGIN_ATTEMPTS = 5;



    @Override
    public AuthResponse register(RegisterRequest request) {
        User user = User.builder()
                .username(request.username())
                .password(passwordEncoder.encode(request.password()))
                .role(request.role())
                .failedLoginAttempts(0)
                .isAccountNonLocked(true)
                .build();

        User savedUser = userRepository.save(user);

        log.info("Register user: {}", savedUser);

        return generateAuthResponse(user);
    }

    @Override
    public AuthResponse login(AuthRequest request) {
        User user = userRepository.findByUsername(request.username())
                .orElseThrow(() -> new UserNotFoundException(request.username()));

        if (!user.isEnabled()) {
            log.warn("Attempt login for locked account by username: " + request.username());
            throw new LockedAccountException(request.username());
        }

        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.username(), request.password()));
        } catch (BadCredentialsException ex) {
            processFailedLogin(user);
            log.warn("Entered wrong password for username: " + user.getUsername());
            throw ex;
        }

        user.setFailedLoginAttempts(0);
        userRepository.save(user);

        log.info("Success login for username: " + user.getUsername());

        return generateAuthResponse(user);
    }

    @Override
    public UserDto getUser(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException(username));

        return new UserDto(user.getId(), user.getUsername(), user.getRole());
    }

    @Override
    public void unlockAccount(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException(username));

        user.setAccountNonLocked(true);
        user.setFailedLoginAttempts(0);
        userRepository.save(user);
    }

    private AuthResponse generateAuthResponse(User user) {
        String token = jwtUtils.generateToken(user);
        String refreshToken = jwtUtils.generateRefreshToken(new HashMap<>(), user);

        return new AuthResponse(token, refreshToken);
    }

    private void processFailedLogin(User user) {
        int failedAttempts = user.getFailedLoginAttempts() + 1;

        user.setFailedLoginAttempts(failedAttempts);

        log.warn("Failed login attempt for username {} number {}", user.getUsername(), failedAttempts);

        if (failedAttempts >= MAX_FAILED_LOGIN_ATTEMPTS) {
            user.setAccountNonLocked(false);

            log.warn("Account for username {} is locked after {} failed login attempts",
                    user.getUsername(), failedAttempts);
        }

        userRepository.save(user);
    }
}
