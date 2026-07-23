package ru.laker.security.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.laker.security.model.dto.UserDto;
import ru.laker.security.service.AuthService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
public class UserController {

    private final AuthService authService;

    @GetMapping("/user")
    @PreAuthorize("hasAnyRole('USER', 'MODERATOR', 'SUPER_ADMIN')")
    public ResponseEntity<UserDto> getUser(Authentication authentication) {
        String username = authentication.getName();

        return new ResponseEntity<>(authService.getUser(username), HttpStatus.OK);
    }

    @GetMapping("/moderator/content")
    @PreAuthorize("hasAnyRole('MODERATOR', 'SUPER_ADMIN')")
    public ResponseEntity<String> moderatorContent() {
        return new ResponseEntity<>("stub moderator content", HttpStatus.OK);
    }

    @GetMapping("/admin/unlock")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ResponseEntity<String> unlockUser(@RequestParam String username) {
        authService.unlockAccount(username);

        return new ResponseEntity<>("Account for username: " + username + " is unlocked", HttpStatus.OK);
    }
}
