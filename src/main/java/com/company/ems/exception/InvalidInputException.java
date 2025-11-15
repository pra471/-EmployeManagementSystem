package com.company.ems.exception;

/**
 * Exception thrown for invalid input during employee operations.
 */
public class InvalidInputException extends EmployeeException {
    public InvalidInputException(String message) {
        super(message);
    }
}
