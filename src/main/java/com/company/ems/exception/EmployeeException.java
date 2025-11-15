package com.company.ems.exception;

/**
 * Custom exception for Employee Management System operations.
 */
public class EmployeeException extends Exception {
    public EmployeeException(String message) {
        super(message);
    }

    public EmployeeException(String message, Throwable cause) {
        super(message, cause);
    }
}
