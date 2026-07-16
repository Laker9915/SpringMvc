package ru.laker.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.laker.entity.dto.EmployeeDto;
import ru.laker.entity.projection.EmployeeProjection;

public interface EmployeeService {
    Page<EmployeeProjection> getAllEmployees(Pageable pageable);

    EmployeeProjection getEmployeeById(Long id);

    EmployeeDto createEmployee(EmployeeDto request);

    EmployeeDto updateEmployee(Long id, EmployeeDto request);

    void deleteEmployeeById(Long id);
}