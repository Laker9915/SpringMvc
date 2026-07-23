package ru.laker.entity.dto;

import jakarta.validation.constraints.NotBlank;

public record DepartmentDto(Long id,
                            @NotBlank String name) {
}
