package com.company.ems.ui;

import com.company.ems.exception.EmployeeException;
import com.company.ems.exception.InvalidInputException;
import com.company.ems.model.Employee;
import com.company.ems.model.EmploymentStatus;
import com.company.ems.repository.EmployeeRepository;
import com.company.ems.service.EmployeeService;
import com.company.ems.util.DataGenerator;
import com.company.ems.util.ReportGenerator;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Main UI class for Employee Management System with interactive menu.
 */
public class EmployeeManagementApp {
    private final Scanner scanner;
    private final EmployeeService employeeService;
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public EmployeeManagementApp() {
        this.scanner = new Scanner(System.in);
        this.employeeService = new EmployeeService(new EmployeeRepository());
    }

    public static void main(String[] args) {
        EmployeeManagementApp app = new EmployeeManagementApp();
        app.run();
    }

    private void run() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║  Employee Management System v1.0      ║");
        System.out.println("║  © 2025 Your Company Inc.             ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");
            
            try {
                switch (choice) {
                    case 1:
                        DataGenerator.generateSampleData(employeeService);
                        break;
                    case 2:
                        addNewEmployee();
                        break;
                    case 3:
                        viewAllEmployees();
                        break;
                    case 4:
                        searchEmployee();
                        break;
                    case 5:
                        updateEmployee();
                        break;
                    case 6:
                        deleteEmployee();
                        break;
                    case 7:
                        generateReports();
                        break;
                    case 8:
                        viewAuditLog();
                        break;
                    case 0:
                        running = false;
                        System.out.println("\n✓ Thank you for using Employee Management System!");
                        break;
                    default:
                        System.out.println("✗ Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("✗ Error: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private void displayMainMenu() {
        System.out.println("\n┌─ MAIN MENU ─────────────────────────────┐");
        System.out.println("│ 1. Load Sample Data                     │");
        System.out.println("│ 2. Add New Employee                     │");
        System.out.println("│ 3. View All Employees                   │");
        System.out.println("│ 4. Search Employee                      │");
        System.out.println("│ 5. Update Employee                      │");
        System.out.println("│ 6. Delete Employee                      │");
        System.out.println("│ 7. Generate Reports                     │");
        System.out.println("│ 8. View Audit Log                       │");
        System.out.println("│ 0. Exit                                 │");
        System.out.println("└─────────────────────────────────────────┘");
    }

    private void addNewEmployee() throws InvalidInputException {
        System.out.println("\n=== Add New Employee ===");
        
        String employeeId = getStringInput("Employee ID (format: AABBCCCC): ");
        String firstName = getStringInput("First Name: ");
        String lastName = getStringInput("Last Name: ");
        String email = getStringInput("Email: ");
        String phoneNumber = getStringInput("Phone Number (10 digits or XXX-XXX-XXXX): ");
        String department = getStringInput("Department: ");
        String position = getStringInput("Position: ");
        double salary = getDoubleInput("Salary: ");
        String dateStr = getStringInput("Date of Joining (yyyy-MM-dd): ");
        String address = getStringInput("Address: ");

        LocalDate dateOfJoining = LocalDate.parse(dateStr, dateFormatter);
        
        employeeService.addEmployee(employeeId, firstName, lastName, email, phoneNumber,
                department, position, salary, dateOfJoining, address);
        
        System.out.println("✓ Employee added successfully!");
    }

    private void viewAllEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();
        
        if (employees.isEmpty()) {
            System.out.println("\n✗ No employees found. Load sample data first.");
            return;
        }

        System.out.println("\n" + "=".repeat(130));
        System.out.println("ALL EMPLOYEES");
        System.out.println("=".repeat(130));
        System.out.printf("%-12s | %-15s | %-15s | %-25s | %-15s | %-15s | %-12s%n",
                "Emp ID", "First Name", "Last Name", "Email", "Department", "Position", "Salary");
        System.out.println("-".repeat(130));
        
        for (Employee emp : employees) {
            System.out.printf("%-12s | %-15s | %-15s | %-25s | %-15s | %-15s | $%-11.2f%n",
                    emp.getEmployeeId(), emp.getFirstName(), emp.getLastName(),
                    emp.getEmail(), emp.getDepartment(), emp.getPosition(), emp.getSalary());
        }
        System.out.println("=".repeat(130));
        System.out.println("Total Employees: " + employees.size());
    }

    private void searchEmployee() throws EmployeeException {
        System.out.println("\n=== Search Employee ===");
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Department");
        System.out.println("3. Search by Position");
        
        int choice = getIntInput("Select search option: ");
        
        switch (choice) {
            case 1:
                searchById();
                break;
            case 2:
                searchByDepartment();
                break;
            case 3:
                searchByPosition();
                break;
            default:
                System.out.println("✗ Invalid choice.");
        }
    }

    private void searchById() throws EmployeeException {
        String employeeId = getStringInput("Enter Employee ID: ");
        Employee employee = employeeService.getEmployee(employeeId);
        displayEmployeeDetails(employee);
    }

    private void searchByDepartment() {
        String department = getStringInput("Enter Department: ");
        List<Employee> employees = employeeService.getEmployeesByDepartment(department);
        
        if (employees.isEmpty()) {
            System.out.println("✗ No employees found in " + department);
            return;
        }
        
        System.out.println("\nEmployees in " + department + ":");
        for (Employee emp : employees) {
            displayEmployeeDetails(emp);
        }
    }

    private void searchByPosition() {
        String position = getStringInput("Enter Position: ");
        List<Employee> employees = employeeService.getEmployeesByPosition(position);
        
        if (employees.isEmpty()) {
            System.out.println("✗ No employees found with position " + position);
            return;
        }
        
        System.out.println("\nEmployees with position " + position + ":");
        for (Employee emp : employees) {
            displayEmployeeDetails(emp);
        }
    }

    private void displayEmployeeDetails(Employee employee) {
        System.out.println("\n" + "─".repeat(60));
        System.out.println("Employee ID       : " + employee.getEmployeeId());
        System.out.println("Name              : " + employee.getFullName());
        System.out.println("Email             : " + employee.getEmail());
        System.out.println("Phone             : " + employee.getPhoneNumber());
        System.out.println("Department        : " + employee.getDepartment());
        System.out.println("Position          : " + employee.getPosition());
        System.out.println("Salary            : $" + String.format("%.2f", employee.getSalary()));
        System.out.println("Date of Joining   : " + employee.getDateOfJoining());
        System.out.println("Status            : " + employee.getStatus().getDisplayName());
        System.out.println("Address           : " + employee.getAddress());
        System.out.println("─".repeat(60));
    }

    private void updateEmployee() throws EmployeeException {
        System.out.println("\n=== Update Employee ===");
        String employeeId = getStringInput("Enter Employee ID: ");
        
        // Verify employee exists
        employeeService.getEmployee(employeeId);
        
        String firstName = getStringInput("New First Name: ");
        String lastName = getStringInput("New Last Name: ");
        String email = getStringInput("New Email: ");
        String phoneNumber = getStringInput("New Phone Number: ");
        String department = getStringInput("New Department: ");
        String position = getStringInput("New Position: ");
        double salary = getDoubleInput("New Salary: ");
        String address = getStringInput("New Address: ");
        
        employeeService.updateEmployee(employeeId, firstName, lastName, email, phoneNumber,
                department, position, salary, address);
        
        System.out.println("✓ Employee updated successfully!");
    }

    private void deleteEmployee() throws EmployeeException {
        System.out.println("\n=== Delete Employee ===");
        String employeeId = getStringInput("Enter Employee ID to delete: ");
        
        System.out.print("Are you sure? (yes/no): ");
        String confirmation = scanner.nextLine().trim().toLowerCase();
        
        if (confirmation.equals("yes")) {
            employeeService.deleteEmployee(employeeId);
            System.out.println("✓ Employee deleted successfully!");
        } else {
            System.out.println("✗ Delete operation cancelled.");
        }
    }

    private void generateReports() {
        System.out.println("\n=== Generate Reports ===");
        System.out.println("1. Employee List Report");
        System.out.println("2. Salary Report");
        System.out.println("3. Department Statistics");
        System.out.println("4. Department Headcount");
        
        int choice = getIntInput("Select report: ");
        
        switch (choice) {
            case 1:
                ReportGenerator.generateEmployeeListReport(employeeService);
                break;
            case 2:
                ReportGenerator.generateSalaryReport(employeeService);
                break;
            case 3:
                ReportGenerator.generateDepartmentStats(employeeService);
                break;
            case 4:
                ReportGenerator.generateDepartmentHeadcount(employeeService);
                break;
            default:
                System.out.println("✗ Invalid choice.");
        }
    }

    private void viewAuditLog() {
        List<String> logs = employeeService.getAuditLog();
        
        if (logs.isEmpty()) {
            System.out.println("\n✗ No audit log entries.");
            return;
        }
        
        System.out.println("\n" + "=".repeat(80));
        System.out.println("AUDIT LOG");
        System.out.println("=".repeat(80));
        for (int i = 0; i < logs.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, logs.get(i));
        }
        System.out.println("=".repeat(80));
    }

    // Input helper methods
    private String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int getIntInput(String prompt) {
        System.out.print(prompt);
        try {
            int value = Integer.parseInt(scanner.nextLine().trim());
            return value;
        } catch (NumberFormatException e) {
            System.out.println("✗ Invalid input. Please enter a valid number.");
            return getIntInput(prompt);
        }
    }

    private double getDoubleInput(String prompt) {
        System.out.print(prompt);
        try {
            double value = Double.parseDouble(scanner.nextLine().trim());
            if (value < 0) {
                System.out.println("✗ Please enter a positive value.");
                return getDoubleInput(prompt);
            }
            return value;
        } catch (NumberFormatException e) {
            System.out.println("✗ Invalid input. Please enter a valid number.");
            return getDoubleInput(prompt);
        }
    }
}
