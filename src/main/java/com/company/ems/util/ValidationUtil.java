package com.company.ems.util;

import java.util.regex.Pattern;

/**
 * Utility class for input validation.
 */
public class ValidationUtil {
    private static final String EMAIL_PATTERN = 
            "^[A-Za-z0-9+_.-]+@(.+)$";
    private static final String PHONE_PATTERN = 
            "^[0-9]{10}$|^[0-9]{3}-[0-9]{3}-[0-9]{4}$";
    private static final String EMPLOYEE_ID_PATTERN = 
            "^[A-Z]{2}[0-9]{6}$";

    /**
     * Validate email format
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return Pattern.matches(EMAIL_PATTERN, email);
    }

    /**
     * Validate phone number format
     */
    public static boolean isValidPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            return false;
        }
        return Pattern.matches(PHONE_PATTERN, phoneNumber);
    }

    /**
     * Validate employee ID format
     */
    public static boolean isValidEmployeeId(String employeeId) {
        if (employeeId == null || employeeId.trim().isEmpty()) {
            return false;
        }
        return Pattern.matches(EMPLOYEE_ID_PATTERN, employeeId);
    }

    /**
     * Validate string is not empty
     */
    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    /**
     * Validate salary is positive
     */
    public static boolean isValidSalary(double salary) {
        return salary > 0;
    }
}
