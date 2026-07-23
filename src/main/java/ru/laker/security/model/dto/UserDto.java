package ru.laker.security.model.dto;

import ru.laker.security.model.enums.Role;

public record UserDto(Long id,
                      String username,
                      Role role) {
}
