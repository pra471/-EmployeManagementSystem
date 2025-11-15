# System Architecture & Design

## Architecture Overview

The Employee Management System follows **Clean Architecture** principles with clear separation of concerns:

```
┌─────────────────────────────────────────────┐
│           User Interface Layer              │
│      (EmployeeManagementApp - Interactive)  │
└──────────────────┬──────────────────────────┘
                   │
┌──────────────────▼──────────────────────────┐
│          Service/Business Logic             │
│          (EmployeeService)                  │
└──────────────────┬──────────────────────────┘
                   │
┌──────────────────▼──────────────────────────┐
│    Repository/Data Access Layer             │
│    (EmployeeRepository)                     │
└──────────────────┬──────────────────────────┘
                   │
┌──────────────────▼──────────────────────────┐
│         Model/Data Objects                  │
│    (Employee, EmploymentStatus)             │
└─────────────────────────────────────────────┘
```

## Package Structure

### 1. **com.company.ems.model** - Data Models
Contains entity classes representing domain objects.

```java
Employee
  ├── employeeId: String
  ├── firstName: String
  ├── lastName: String
  ├── email: String
  ├── phoneNumber: String
  ├── department: String
  ├── position: String
  ├── salary: double
  ├── dateOfJoining: LocalDate
  ├── status: EmploymentStatus
  └── address: String
```

**EmploymentStatus Enum**
- ACTIVE
- INACTIVE
- ON_LEAVE
- TERMINATED

### 2. **com.company.ems.service** - Business Logic
`EmployeeService` handles all business operations:
- Employee CRUD operations
- Validation and error handling
- Financial calculations (payroll, average salary)
- Department-wise analytics
- Status management

**Key Methods**:
```java
addEmployee()              // Add with validation
updateEmployee()           // Update existing
deleteEmployee()           // Remove employee
getEmployee()             // Retrieve by ID
getAllEmployees()         // Get all employees
getEmployeesByDepartment()// Filter by dept
getEmployeesByPosition()  // Filter by position
getTotalPayroll()         // Sum of all salaries
getAverageSalary()        // Average salary
getDepartmentSalaryStats()// Salary per dept
```

### 3. **com.company.ems.repository** - Data Access
`EmployeeRepository` provides persistence operations:
- In-memory HashMap storage
- CRUD operations
- Search/filtering
- Audit logging

**Data Structure**:
```
HashMap<String, Employee>  // ID -> Employee mapping
List<String> auditLog      // Operation tracking
```

### 4. **com.company.ems.exception** - Error Handling
Custom exception hierarchy for better error management:

```
Exception
  └── EmployeeException (base custom exception)
      └── InvalidInputException (validation errors)
```

### 5. **com.company.ems.util** - Utilities

**ValidationUtil**
- Email validation (regex pattern)
- Phone number validation (10 digits or XXX-XXX-XXXX)
- Employee ID validation (AABBCCCC format)
- String and salary validation

**DataGenerator**
- Loads 10 sample employees
- Covers all departments
- Realistic data for testing

**ReportGenerator**
- Employee list report
- Salary report (sorted)
- Department statistics
- Headcount analysis

### 6. **com.company.ems.ui** - User Interface
`EmployeeManagementApp` provides interactive CLI:
- Main menu with 9 options
- Input validation and prompts
- Formatted output tables
- Error handling with user feedback

### 7. **com.company.ems** - Testing
`EmployeeServiceTest` contains unit tests:
- Add/update/delete operations
- Search functionality
- Validation testing
- Payroll calculations

## Design Patterns Implemented

### 1. **Service Pattern**
- Separates business logic from UI
- `EmployeeService` acts as façade
- Reusable across different UIs

### 2. **Repository Pattern**
- Abstracts data access
- Easy to swap storage (in-memory → database)
- Testable code

### 3. **Factory Pattern**
- Employee object creation
- Consistent initialization

### 4. **Strategy Pattern**
- Multiple search strategies
- By ID, Department, Position

### 5. **Singleton Pattern** (Application-level)
- Single service instance per app
- Consistent state

### 6. **Observer Pattern**
- Audit log tracks all operations
- Compliance and monitoring

## Data Flow Examples

### Add Employee Flow
```
User Input (UI)
    ↓
EmployeeManagementApp.addNewEmployee()
    ↓
ValidationUtil.validate(email, phone, id)
    ↓
EmployeeService.addEmployee()
    ↓
Employee.new() [Create object]
    ↓
EmployeeRepository.save()
    ↓
auditLog.append() [Log operation]
    ↓
Success message to user
```

### Search Employee Flow
```
User searches by ID
    ↓
EmployeeService.getEmployee(id)
    ↓
EmployeeRepository.findById(id)
    ↓
HashMap.get(id)
    ↓
Return Employee or throw exception
```

### Generate Report Flow
```
User requests report
    ↓
ReportGenerator.generateReport()
    ↓
EmployeeService.getAllEmployees()
    ↓
Apply filtering/sorting (Streams API)
    ↓
Format output (tables, statistics)
    ↓
Display to user
```

## Key Technologies

| Component | Technology | Purpose |
|-----------|-----------|---------|
| Language | Java 11+ | Core language |
| Build Tool | Maven 3.6+ | Dependency & build management |
| Testing | JUnit 4 | Unit testing |
| Logging | SLF4J + SimpleLogger | Application logging |
| JSON | GSON | Future API integration |

## Validation Strategy

### Input Validation
```
Email     → Regex pattern matching
Phone     → 10 digits or XXX-XXX-XXXX
Employee ID → AABBCCCC format (2 letters + 6 digits)
Salary    → Must be positive
Names     → Non-empty strings
```

### Business Validation
```
Duplicate ID  → Reject with exception
Empty fields  → Reject with InvalidInputException
Invalid status → Use enum for type safety
```

## Performance Characteristics

| Operation | Time Complexity | Space Complexity |
|-----------|---|---|
| Find by ID | O(1) | O(1) |
| Find all | O(n) | O(n) |
| Filter by dept | O(n) | O(n) |
| Add employee | O(1) | O(1) |
| Delete employee | O(1) | O(1) |

Where n = number of employees

## Future Extensibility

### Database Integration
```
EmployeeService (unchanged)
    ↓
EmployeeRepository (interface)
    ├── InMemoryRepository (current)
    └── DatabaseRepository (future)
        └── JPA/Hibernate implementation
```

### API Layer
```
EmployeeService (current)
    ↓
REST Controller (future)
    └── Spring Boot endpoints
        ├── GET /api/employees
        ├── POST /api/employees
        ├── PUT /api/employees/{id}
        └── DELETE /api/employees/{id}
```

### Authentication
```
Current: None
Future: JWT/OAuth2 via Spring Security
```

## Scalability Considerations

### Current Limitations
- In-memory storage (max ~10k employees)
- Single-threaded
- No distributed processing

### Scaling Path
1. Add database (PostgreSQL/MySQL)
2. Implement caching (Redis)
3. Add message queue (RabbitMQ/Kafka)
4. Microservices architecture
5. Cloud deployment (AWS/Azure/GCP)

## Security Features

✓ Input validation prevents injection
✓ Enum types prevent invalid states
✓ Null checking in methods
✓ Audit logging for compliance
✓ No sensitive data in logs

## Testing Strategy

### Unit Tests (Current)
- Input validation tests
- CRUD operation tests
- Search/filter tests
- Exception handling tests

### Future Tests
- Integration tests (DB)
- Performance tests
- Load tests
- Security tests

## Code Quality Standards

✓ Follows Java naming conventions
✓ Meaningful variable/method names
✓ Proper exception handling
✓ Resource management
✓ Code documentation (JavaDoc)
✓ Consistent formatting

## Deployment

### Building
```bash
mvn clean install
```

### Running
```bash
mvn exec:java -Dexec.mainClass="com.company.ems.ui.EmployeeManagementApp"
```

### JAR Generation
```bash
mvn clean package
java -jar target/employee-management-system-1.0.0.jar
```

---

**Architecture Version**: 1.0
**Last Updated**: November 15, 2025
**Status**: Production Ready
