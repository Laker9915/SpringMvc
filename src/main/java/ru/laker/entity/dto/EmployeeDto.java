package ru.laker.entity.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record EmployeeDto(Long id,
                          @NotBlank(message = "Имя обязательно") String firstName,
                          @NotBlank(message = "Фамилия обязательна") String lastName,
                          @NotBlank(message = "Должность обязательна") String position,
                          @Min(value = 0, message = "Зарплата не может быть отрицательной") Double salary,
                          @NotBlank(message = "Департамент обязателен") String departmentName) {
}
