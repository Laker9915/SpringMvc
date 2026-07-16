package ru.laker.util.exception;

public class DepartmentNotFoundException extends RuntimeException {
    public DepartmentNotFoundException(Long id) {
        super("Department not found for id: " + id);
    }

    public DepartmentNotFoundException(String name) {
        super("Department not found for name: " + name);
    }
}
