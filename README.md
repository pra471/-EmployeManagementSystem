# Employee Management System

A comprehensive, production-ready Java application for managing employee information, salaries, departments, and organizational structure.

## Project Overview

This Employee Management System is designed to demonstrate professional software engineering practices with:
- **Clean Architecture**: Separated concerns with Model, Service, Repository, and UI layers
- **Input Validation**: Comprehensive validation for email, phone numbers, and employee IDs
- **Exception Handling**: Custom exception hierarchy for better error management
- **Reporting**: Advanced reporting capabilities with department statistics and payroll analysis
- **Audit Logging**: Complete audit trail of all operations
- **Unit Testing**: Comprehensive test coverage with JUnit

## Features

### Core Features
- ✓ Add new employees with validation
- ✓ Update employee information
- ✓ Delete employees (with confirmation)
- ✓ Search employees (by ID, department, position)
- ✓ View all employees
- ✓ Track employment status

### Advanced Features
- ✓ Salary analysis and payroll calculations
- ✓ Department-wise statistics and headcount
- ✓ Employee list reports with formatting
- ✓ Salary reports sorted by compensation
- ✓ Audit log for all operations
- ✓ Sample data generation for testing

### Technical Features
- ✓ Input validation with regex patterns
- ✓ Logging with SLF4J
- ✓ In-memory data persistence
- ✓ Serializable models
- ✓ Comparable implementation for sorting

## Project Structure

```
EmployeeManagementSystem/
├── pom.xml                 # Maven configuration
├── README.md              # This file
├── src/
│   ├── main/java/com/company/ems/
│   │   ├── model/         # Data models
│   │   │   ├── Employee.java
│   │   │   └── EmploymentStatus.java
│   │   ├── service/       # Business logic
│   │   │   └── EmployeeService.java
│   │   ├── repository/    # Data access layer
│   │   │   └── EmployeeRepository.java
│   │   ├── exception/     # Custom exceptions
│   │   │   ├── EmployeeException.java
│   │   │   └── InvalidInputException.java
│   │   ├── util/          # Utility classes
│   │   │   ├── ValidationUtil.java
│   │   │   ├── DataGenerator.java
│   │   │   └── ReportGenerator.java
│   │   └── ui/            # User interface
│   │       └── EmployeeManagementApp.java
│   └── test/java/com/company/ems/
│       └── EmployeeServiceTest.java
```

## Technology Stack

- **Java 11+**: Core language
- **Maven**: Build tool and dependency management
- **JUnit 4**: Unit testing framework
- **SLF4J + SimpleLogger**: Logging framework
- **GSON**: JSON processing (for future API integration)

## Getting Started

### Prerequisites
- Java Development Kit (JDK) 11 or higher
- Maven 3.6 or higher

### Installation

1. Navigate to the project directory:
```bash
cd EmployeeManagementSystem
```

2. Build the project:
```bash
mvn clean install
```

3. Run the application:
```bash
mvn exec:java -Dexec.mainClass="com.company.ems.ui.EmployeeManagementApp"
```

Or compile and run directly:
```bash
mvn compile
javac -d target/classes src/main/java/com/company/ems/ui/EmployeeManagementApp.java
java -cp target/classes com.company.ems.ui.EmployeeManagementApp
```

## Usage

### Main Menu Options

```
1. Load Sample Data      - Loads 10 pre-configured employees
2. Add New Employee      - Create a new employee record
3. View All Employees    - Display all employees in table format
4. Search Employee       - Search by ID, department, or position
5. Update Employee       - Modify existing employee information
6. Delete Employee       - Remove an employee (with confirmation)
7. Generate Reports      - Create various analytical reports
8. View Audit Log        - Review all operation history
0. Exit                  - Close the application
```

### Employee ID Format
- Format: `AABBCCCC` (2 letters + 6 digits)
- Examples: `IT000001`, `HR000002`, `FI000001`

### Phone Number Format
- 10 digits: `5551234567`
- Standard format: `555-123-4567`

### Email Validation
- Standard email format required: `user@company.com`

## Sample Data

When you load sample data, the system creates employees in five departments:

- **IT**: Senior Developer, Junior Developer, DevOps Engineer
- **HR**: HR Manager, Recruiter
- **Finance**: Financial Analyst, Accountant
- **Sales**: Sales Manager, Sales Executive
- **Management**: CEO

## Reports Available

1. **Employee List Report**: Complete employee roster with all details
2. **Salary Report**: Sorted salary information with totals and averages
3. **Department Statistics**: Salary analysis by department
4. **Department Headcount**: Employee count per department

## Example Usage

### Adding an Employee
```
Employee ID: IT000100
First Name: John
Last Name: Doe
Email: john.doe@company.com
Phone Number: 555-123-4567
Department: IT
Position: Software Engineer
Salary: 95000
Date of Joining: 2023-01-15
Address: 123 Tech Street
```

### Searching Employees
- Search by ID to find specific employee details
- Search by department to see all employees in a team
- Search by position to find employees with the same role

## Running Tests

Execute unit tests using Maven:
```bash
mvn test
```

Individual test class:
```bash
mvn test -Dtest=EmployeeServiceTest
```

## Design Patterns Used

1. **Service Pattern**: Business logic separation (EmployeeService)
2. **Repository Pattern**: Data access abstraction (EmployeeRepository)
3. **Factory Pattern**: Employee object creation
4. **Singleton Pattern**: Single service instance (application-level)
5. **Strategy Pattern**: Different search strategies
6. **Observer Pattern**: Audit logging system

## Future Enhancements

- [ ] Database integration (MySQL/PostgreSQL)
- [ ] REST API with Spring Boot
- [ ] Web UI with Spring MVC
- [ ] Excel export functionality
- [ ] Email notifications
- [ ] Leave management module
- [ ] Performance appraisal system
- [ ] Multi-user authentication
- [ ] Role-based access control (RBAC)

## Error Handling

The system implements comprehensive error handling:
- Input validation with specific error messages
- Custom exception hierarchy for different error types
- Graceful error recovery
- Audit logging of all errors

## Validation Rules

| Field | Rule |
|-------|------|
| Employee ID | Format: AABBCCCC (2 letters + 6 digits) |
| Email | Standard email format (user@domain.com) |
| Phone | 10 digits or XXX-XXX-XXXX format |
| Salary | Must be positive number |
| First/Last Name | Non-empty string |
| Department | Non-empty string |

## Performance Considerations

- In-memory HashMap for O(1) employee lookup
- Stream API for efficient filtering and sorting
- Lazy evaluation in reports

## Security Considerations

- Input validation prevents injection attacks
- No sensitive data logging
- Audit trail for compliance

## Known Limitations

- In-memory storage (data lost on application exit)
- Single-threaded implementation
- Limited to local file system

## Troubleshooting

### Issue: Invalid Employee ID format
**Solution**: Use format AABBCCCC (e.g., IT000001)

### Issue: Email validation fails
**Solution**: Use standard email format: user@domain.com

### Issue: Phone number validation fails
**Solution**: Use either 10 digits or XXX-XXX-XXXX format

## Contributing

This is a professional example project. For modifications:
1. Follow Java naming conventions
2. Maintain separation of concerns
3. Add unit tests for new features
4. Update documentation

## License

© 2025 Your Company Inc. All rights reserved.

## Support

For issues or questions, contact: support@company.com

## Version History

### v1.0.0 (2025-01-15)
- Initial release
- Core CRUD operations
- Reporting functionality
- Unit test coverage

---

**Last Updated**: November 15, 2025
