package com.company.ems.repository;

import com.company.ems.model.Employee;
import java.util.*;

/**
 * Repository class for Employee CRUD operations with in-memory storage.
 */
public class EmployeeRepository {
    private final Map<String, Employee> employees = new HashMap<>();
    private final List<String> auditLog = new ArrayList<>();

    /**
     * Save or update an employee
     */
    public void save(Employee employee) {
        if (employee == null || employee.getEmployeeId() == null) {
            throw new IllegalArgumentException("Employee and Employee ID cannot be null");
        }
        employees.put(employee.getEmployeeId(), employee);
        auditLog.add("SAVE: Employee " + employee.getEmployeeId() + " saved at " + new Date());
    }

    /**
     * Find employee by ID
     */
    public Employee findById(String employeeId) {
        return employees.get(employeeId);
    }

    /**
     * Find all employees
     */
    public List<Employee> findAll() {
        return new ArrayList<>(employees.values());
    }

    /**
     * Find employees by department
     */
    public List<Employee> findByDepartment(String department) {
        List<Employee> result = new ArrayList<>();
        for (Employee emp : employees.values()) {
            if (emp.getDepartment() != null && emp.getDepartment().equals(department)) {
                result.add(emp);
            }
        }
        return result;
    }

    /**
     * Find employees by position
     */
    public List<Employee> findByPosition(String position) {
        List<Employee> result = new ArrayList<>();
        for (Employee emp : employees.values()) {
            if (emp.getPosition() != null && emp.getPosition().equals(position)) {
                result.add(emp);
            }
        }
        return result;
    }

    /**
     * Delete employee by ID
     */
    public boolean delete(String employeeId) {
        if (employees.containsKey(employeeId)) {
            employees.remove(employeeId);
            auditLog.add("DELETE: Employee " + employeeId + " deleted at " + new Date());
            return true;
        }
        return false;
    }

    /**
     * Check if employee exists
     */
    public boolean exists(String employeeId) {
        return employees.containsKey(employeeId);
    }

    /**
     * Get total count of employees
     */
    public long count() {
        return employees.size();
    }

    /**
     * Get audit log
     */
    public List<String> getAuditLog() {
        return new ArrayList<>(auditLog);
    }

    /**
     * Clear all data
     */
    public void clear() {
        employees.clear();
        auditLog.add("CLEAR: All employees cleared at " + new Date());
    }
}
