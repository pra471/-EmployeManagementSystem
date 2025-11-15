package com.company.ems;

import com.company.ems.exception.EmployeeException;
import com.company.ems.exception.InvalidInputException;
import com.company.ems.model.Employee;
import com.company.ems.repository.EmployeeRepository;
import com.company.ems.service.EmployeeService;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.Assert.*;

/**
 * Unit tests for EmployeeService class.
 */
public class EmployeeServiceTest {
    private EmployeeService employeeService;
    private EmployeeRepository repository;

    @Before
    public void setUp() {
        repository = new EmployeeRepository();
        employeeService = new EmployeeService(repository);
    }

    @Test
    public void testAddEmployee() throws InvalidInputException {
        employeeService.addEmployee("IT000001", "John", "Doe", "john@company.com",
                "5551234567", "IT", "Developer", 80000,
                LocalDate.of(2020, 1, 15), "123 Main St");

        Employee employee = employeeService.getEmployee("IT000001");
        assertNotNull(employee);
        assertEquals("John", employee.getFirstName());
        assertEquals("IT", employee.getDepartment());
    }

    @Test
    public void testUpdateEmployee() throws InvalidInputException, EmployeeException {
        employeeService.addEmployee("IT000002", "Jane", "Smith", "jane@company.com",
                "5552345678", "IT", "Developer", 85000,
                LocalDate.of(2021, 3, 20), "456 Oak Ave");

        employeeService.updateEmployee("IT000002", "Jane", "Smith", "jane.new@company.com",
                "5552345678", "IT", "Senior Developer", 95000, "789 Pine St");

        Employee employee = employeeService.getEmployee("IT000002");
        assertEquals("jane.new@company.com", employee.getEmail());
        assertEquals("Senior Developer", employee.getPosition());
    }

    @Test
    public void testDeleteEmployee() throws InvalidInputException, EmployeeException {
        employeeService.addEmployee("IT000003", "Bob", "Johnson", "bob@company.com",
                "5553456789", "IT", "Developer", 80000,
                LocalDate.of(2022, 6, 10), "321 Elm St");

        employeeService.deleteEmployee("IT000003");
        
        try {
            employeeService.getEmployee("IT000003");
            fail("Expected EmployeeException");
        } catch (EmployeeException e) {
            assertTrue(true);
        }
    }

    @Test
    public void testGetEmployeesByDepartment() throws InvalidInputException {
        employeeService.addEmployee("IT000004", "Alice", "Brown", "alice@company.com",
                "5554567890", "IT", "Developer", 82000,
                LocalDate.of(2020, 8, 5), "555 Maple Dr");
        
        employeeService.addEmployee("HR000001", "Charlie", "Davis", "charlie@company.com",
                "5555678901", "HR", "Manager", 90000,
                LocalDate.of(2019, 4, 12), "666 Birch Ln");

        List<Employee> itEmployees = employeeService.getEmployeesByDepartment("IT");
        assertEquals(1, itEmployees.size());
        assertEquals("IT000004", itEmployees.get(0).getEmployeeId());
    }

    @Test(expected = InvalidInputException.class)
    public void testAddEmployeeInvalidEmail() throws InvalidInputException {
        employeeService.addEmployee("IT000005", "Test", "User", "invalidemail",
                "5556789012", "IT", "Developer", 80000,
                LocalDate.of(2022, 1, 1), "777 Cedar St");
    }

    @Test(expected = InvalidInputException.class)
    public void testAddEmployeeInvalidPhoneNumber() throws InvalidInputException {
        employeeService.addEmployee("IT000006", "Test", "User", "test@company.com",
                "123", "IT", "Developer", 80000,
                LocalDate.of(2022, 1, 1), "888 Oak St");
    }

    @Test
    public void testGetTotalPayroll() throws InvalidInputException {
        employeeService.addEmployee("IT000007", "Employee1", "One", "emp1@company.com",
                "5557890123", "IT", "Developer", 100000,
                LocalDate.of(2020, 1, 1), "999 Pine Ave");
        
        employeeService.addEmployee("IT000008", "Employee2", "Two", "emp2@company.com",
                "5558901234", "IT", "Developer", 80000,
                LocalDate.of(2021, 1, 1), "1000 Elm Ave");

        double totalPayroll = employeeService.getTotalPayroll();
        assertEquals(180000, totalPayroll, 0.01);
    }
}
