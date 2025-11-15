package com.company.ems.service;

import com.company.ems.exception.EmployeeException;
import com.company.ems.exception.InvalidInputException;
import com.company.ems.model.Employee;
import com.company.ems.model.EmploymentStatus;
import com.company.ems.repository.EmployeeRepository;
import com.company.ems.util.ValidationUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Business logic service for Employee Management System.
 */
public class EmployeeService {
    private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);
    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    /**
     * Add a new employee with validation
     */
    public void addEmployee(String employeeId, String firstName, String lastName, String email,
                          String phoneNumber, String department, String position,
                          double salary, LocalDate dateOfJoining, String address)
            throws InvalidInputException {
        
        // Validation
        if (!ValidationUtil.isValidEmployeeId(employeeId)) {
            throw new InvalidInputException("Invalid Employee ID format");
        }
        if (!ValidationUtil.isValidEmail(email)) {
            throw new InvalidInputException("Invalid email format");
        }
        if (!ValidationUtil.isValidPhoneNumber(phoneNumber)) {
            throw new InvalidInputException("Invalid phone number");
        }
        if (salary < 0) {
            throw new InvalidInputException("Salary cannot be negative");
        }
        if (repository.exists(employeeId)) {
            throw new InvalidInputException("Employee ID already exists");
        }

        Employee employee = new Employee(employeeId, firstName, lastName, email, phoneNumber,
                department, position, salary, dateOfJoining, EmploymentStatus.ACTIVE, address);
        
        repository.save(employee);
        logger.info("Employee added successfully: {}", employeeId);
    }

    /**
     * Update employee information
     */
    public void updateEmployee(String employeeId, String firstName, String lastName,
                              String email, String phoneNumber, String department,
                              String position, double salary, String address)
            throws EmployeeException {
        
        Employee employee = repository.findById(employeeId);
        if (employee == null) {
            throw new EmployeeException("Employee not found: " + employeeId);
        }

        if (!ValidationUtil.isValidEmail(email)) {
            throw new InvalidInputException("Invalid email format");
        }
        if (!ValidationUtil.isValidPhoneNumber(phoneNumber)) {
            throw new InvalidInputException("Invalid phone number");
        }

        employee.setFirstName(firstName);
        employee.setLastName(lastName);
        employee.setEmail(email);
        employee.setPhoneNumber(phoneNumber);
        employee.setDepartment(department);
        employee.setPosition(position);
        employee.setSalary(salary);
        employee.setAddress(address);

        repository.save(employee);
        logger.info("Employee updated: {}", employeeId);
    }

    /**
     * Get employee by ID
     */
    public Employee getEmployee(String employeeId) throws EmployeeException {
        Employee employee = repository.findById(employeeId);
        if (employee == null) {
            throw new EmployeeException("Employee not found: " + employeeId);
        }
        return employee;
    }

    /**
     * Get all employees
     */
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    /**
     * Delete employee
     */
    public void deleteEmployee(String employeeId) throws EmployeeException {
        if (!repository.delete(employeeId)) {
            throw new EmployeeException("Employee not found: " + employeeId);
        }
        logger.info("Employee deleted: {}", employeeId);
    }

    /**
     * Get employees by department
     */
    public List<Employee> getEmployeesByDepartment(String department) {
        return repository.findByDepartment(department);
    }

    /**
     * Get employees by position
     */
    public List<Employee> getEmployeesByPosition(String position) {
        return repository.findByPosition(position);
    }

    /**
     * Get employees earning more than specified salary
     */
    public List<Employee> getEmployeesByMinSalary(double minSalary) {
        return repository.findAll().stream()
                .filter(emp -> emp.getSalary() >= minSalary)
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .collect(Collectors.toList());
    }

    /**
     * Get total payroll
     */
    public double getTotalPayroll() {
        return repository.findAll().stream()
                .mapToDouble(Employee::getSalary)
                .sum();
    }

    /**
     * Get average salary
     */
    public double getAverageSalary() {
        List<Employee> allEmployees = repository.findAll();
        if (allEmployees.isEmpty()) {
            return 0;
        }
        return getTotalPayroll() / allEmployees.size();
    }

    /**
     * Get department-wise salary statistics
     */
    public Map<String, Double> getDepartmentSalaryStats() {
        Map<String, Double> stats = new HashMap<>();
        repository.findAll().forEach(emp -> {
            String dept = emp.getDepartment();
            stats.put(dept, stats.getOrDefault(dept, 0.0) + emp.getSalary());
        });
        return stats;
    }

    /**
     * Update employee status
     */
    public void updateEmployeeStatus(String employeeId, EmploymentStatus status)
            throws EmployeeException {
        Employee employee = repository.findById(employeeId);
        if (employee == null) {
            throw new EmployeeException("Employee not found: " + employeeId);
        }
        employee.setStatus(status);
        repository.save(employee);
        logger.info("Employee status updated: {} - {}", employeeId, status);
    }

    /**
     * Get total number of employees
     */
    public long getTotalEmployees() {
        return repository.count();
    }

    /**
     * Get audit log
     */
    public List<String> getAuditLog() {
        return repository.getAuditLog();
    }
}
