package com.company.ems.util;

import com.company.ems.exception.InvalidInputException;
import com.company.ems.service.EmployeeService;

import java.time.LocalDate;

/**
 * Utility class to generate sample employee data for testing.
 */
public class DataGenerator {

    public static void generateSampleData(EmployeeService service) {
        try {
            // IT Department
            service.addEmployee("IT000001", "John", "Smith", "john.smith@company.com",
                    "555-123-4567", "IT", "Senior Developer", 120000,
                    LocalDate.of(2018, 5, 15), "123 Tech Street");

            service.addEmployee("IT000002", "Sarah", "Johnson", "sarah.johnson@company.com",
                    "555-234-5678", "IT", "Junior Developer", 80000,
                    LocalDate.of(2021, 3, 20), "456 Code Avenue");

            service.addEmployee("IT000003", "Michael", "Brown", "michael.brown@company.com",
                    "555-345-6789", "IT", "DevOps Engineer", 110000,
                    LocalDate.of(2019, 7, 10), "789 Server Lane");

            // HR Department
            service.addEmployee("HR000001", "Emily", "Davis", "emily.davis@company.com",
                    "555-456-7890", "HR", "HR Manager", 95000,
                    LocalDate.of(2017, 1, 5), "321 People Road");

            service.addEmployee("HR000002", "David", "Miller", "david.miller@company.com",
                    "555-567-8901", "HR", "Recruiter", 70000,
                    LocalDate.of(2020, 9, 12), "654 Talent Drive");

            // Finance Department
            service.addEmployee("FI000001", "Lisa", "Anderson", "lisa.anderson@company.com",
                    "555-678-9012", "Finance", "Financial Analyst", 85000,
                    LocalDate.of(2019, 4, 8), "987 Money Street");

            service.addEmployee("FI000002", "Robert", "Taylor", "robert.taylor@company.com",
                    "555-789-0123", "Finance", "Accountant", 75000,
                    LocalDate.of(2020, 6, 22), "147 Balance Lane");

            // Sales Department
            service.addEmployee("SA000001", "Jennifer", "Wilson", "jennifer.wilson@company.com",
                    "555-890-1234", "Sales", "Sales Manager", 100000,
                    LocalDate.of(2016, 2, 14), "258 Revenue Avenue");

            service.addEmployee("SA000002", "James", "Moore", "james.moore@company.com",
                    "555-901-2345", "Sales", "Sales Executive", 65000,
                    LocalDate.of(2021, 8, 30), "369 Deal Drive");

            // Management
            service.addEmployee("MG000001", "William", "Jackson", "william.jackson@company.com",
                    "555-012-3456", "Management", "CEO", 200000,
                    LocalDate.of(2010, 1, 1), "999 Executive Plaza");

            System.out.println("✓ Sample data loaded successfully!");
        } catch (InvalidInputException e) {
            System.err.println("Error loading sample data: " + e.getMessage());
        }
    }
}
