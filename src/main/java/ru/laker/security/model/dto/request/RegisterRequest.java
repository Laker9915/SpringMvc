package ru.laker.security.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import ru.laker.security.model.enums.Role;

public record RegisterRequest(@NotBlank String username,
                              @NotBlank String password,
                              @NotNull Role role) {
}
