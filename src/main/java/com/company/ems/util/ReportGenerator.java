package com.company.ems.util;

import com.company.ems.model.Employee;
import com.company.ems.service.EmployeeService;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Utility class to generate various reports.
 */
public class ReportGenerator {

    /**
     * Generate employee list report
     */
    public static void generateEmployeeListReport(EmployeeService service) {
        List<Employee> employees = service.getAllEmployees();
        System.out.println("\n" + "=".repeat(120));
        System.out.println("EMPLOYEE LIST REPORT");
        System.out.println("=".repeat(120));
        System.out.printf("%-12s | %-20s | %-20s | %-25s | %-15s | %-20s%n",
                "Employee ID", "First Name", "Last Name", "Email", "Department", "Position");
        System.out.println("-".repeat(120));
        for (Employee emp : employees) {
            System.out.printf("%-12s | %-20s | %-20s | %-25s | %-15s | %-20s%n",
                    emp.getEmployeeId(), emp.getFirstName(), emp.getLastName(),
                    emp.getEmail(), emp.getDepartment(), emp.getPosition());
        }
        System.out.println("=".repeat(120));
        System.out.println("Total Employees: " + employees.size());
    }

    /**
     * Generate salary report
     */
    public static void generateSalaryReport(EmployeeService service) {
        List<Employee> employees = service.getAllEmployees();
        System.out.println("\n" + "=".repeat(100));
        System.out.println("SALARY REPORT");
        System.out.println("=".repeat(100));
        System.out.printf("%-12s | %-20s | %-15s | %-20s | %-15s%n",
                "Employee ID", "Name", "Department", "Position", "Salary");
        System.out.println("-".repeat(100));
        for (Employee emp : employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .collect(Collectors.toList())) {
            System.out.printf("%-12s | %-20s | %-15s | %-20s | $%-14.2f%n",
                    emp.getEmployeeId(), emp.getFullName(), emp.getDepartment(),
                    emp.getPosition(), emp.getSalary());
        }
        System.out.println("-".repeat(100));
        System.out.printf("Total Payroll: $%.2f%n", service.getTotalPayroll());
        System.out.printf("Average Salary: $%.2f%n", service.getAverageSalary());
        System.out.println("=".repeat(100));
    }

    /**
     * Generate department statistics
     */
    public static void generateDepartmentStats(EmployeeService service) {
        Map<String, Double> stats = service.getDepartmentSalaryStats();
        System.out.println("\n" + "=".repeat(60));
        System.out.println("DEPARTMENT SALARY STATISTICS");
        System.out.println("=".repeat(60));
        System.out.printf("%-20s | %-20s%n", "Department", "Total Salary");
        System.out.println("-".repeat(60));
        for (Map.Entry<String, Double> entry : stats.entrySet()) {
            System.out.printf("%-20s | $%-19.2f%n", entry.getKey(), entry.getValue());
        }
        System.out.println("=".repeat(60));
    }

    /**
     * Generate department-wise employee count
     */
    public static void generateDepartmentHeadcount(EmployeeService service) {
        Map<String, Long> headcount = service.getAllEmployees().stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("DEPARTMENT HEADCOUNT");
        System.out.println("=".repeat(50));
        System.out.printf("%-20s | %-10s%n", "Department", "Count");
        System.out.println("-".repeat(50));
        for (Map.Entry<String, Long> entry : headcount.entrySet()) {
            System.out.printf("%-20s | %-10d%n", entry.getKey(), entry.getValue());
        }
        System.out.println("=".repeat(50));
    }
}
