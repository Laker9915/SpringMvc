package ru.laker.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.laker.entity.Department;
import ru.laker.entity.Employee;
import ru.laker.entity.dto.EmployeeDto;
import ru.laker.entity.projection.EmployeeProjection;
import ru.laker.mapper.EmployeeMapper;
import ru.laker.repository.DepartmentRepository;
import ru.laker.repository.EmployeeRepository;
import ru.laker.service.EmployeeService;
import ru.laker.util.exception.DepartmentNotFoundException;
import ru.laker.util.exception.EmployeeNotFoundException;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final EmployeeMapper employeeMapper;

    @Override
    public Page<EmployeeProjection> getAllEmployees(Pageable pageable) {
        return employeeRepository.findAllBy(pageable);
    }

    @Override
    public EmployeeProjection getEmployeeById(Long id) {
        return employeeRepository.findProjectionById(id);
    }

    @Override
    @Transactional
    public EmployeeDto createEmployee(EmployeeDto dto) {
        Employee employee = employeeMapper.toEntity(dto);

        Department department = departmentRepository.findByName(dto.departmentName())
                .orElseThrow(() -> new DepartmentNotFoundException(dto.departmentName()));

        employee.setDepartment(department);

        Employee savedEmployee = employeeRepository.save(employee);

        return employeeMapper.toDto(savedEmployee);
    }

    @Override
    @Transactional
    public EmployeeDto updateEmployee(Long id, EmployeeDto dto) {
        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));

        employeeMapper.partialUpdate(existingEmployee, dto);

        Department department = departmentRepository.findByName(dto.departmentName())
                .orElseThrow(() -> new DepartmentNotFoundException(dto.departmentName()));

        existingEmployee.setDepartment(department);

        Employee updatedEmployee = employeeRepository.save(existingEmployee);

        return employeeMapper.toDto(updatedEmployee);
    }

    @Override
    @Transactional
    public void deleteEmployeeById(Long id) {
        employeeRepository.deleteById(id);
    }
}
