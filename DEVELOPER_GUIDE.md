# Developer Reference Guide

## Quick Command Reference

### Build & Run
```powershell
# Navigate to project
cd c:\Users\prath\java\EmployeeManagementSystem

# Clean and build
mvn clean install

# Run application
mvn exec:java -Dexec.mainClass="com.company.ems.ui.EmployeeManagementApp"

# Run tests
mvn test

# Run specific test
mvn test -Dtest=EmployeeServiceTest
```

### IDE Setup (IntelliJ IDEA)
```
1. File → Open → Select EmployeeManagementSystem folder
2. IntelliJ will auto-detect Maven project
3. Right-click pom.xml → Run Maven → install
4. Run → Run 'EmployeeManagementApp'
```

### IDE Setup (Eclipse)
```
1. File → Import → Existing Maven Projects
2. Select EmployeeManagementSystem folder
3. Finish (Maven will auto-configure)
4. Right-click project → Run As → Maven build...
5. Goals: exec:java -Dexec.mainClass="com.company.ems.ui.EmployeeManagementApp"
```

---

## Code Examples

### Adding a New Employee (Programmatic)
```java
EmployeeService service = new EmployeeService(new EmployeeRepository());

// Add employee
service.addEmployee(
    "IT000099",                      // Employee ID
    "John",                          // First Name
    "Developer",                     // Last Name
    "john@company.com",              // Email
    "555-123-4567",                  // Phone
    "IT",                            // Department
    "Senior Developer",              // Position
    120000,                          // Salary
    LocalDate.of(2023, 1, 15),      // Joining Date
    "123 Tech Street"                // Address
);

// Retrieve employee
Employee emp = service.getEmployee("IT000099");
System.out.println(emp);
```

### Searching Employees
```java
// By ID
Employee employee = service.getEmployee("IT000001");

// By Department
List<Employee> itEmployees = service.getEmployeesByDepartment("IT");

// By Position
List<Employee> developers = service.getEmployeesByPosition("Developer");

// High earners
List<Employee> topEarners = service.getEmployeesByMinSalary(100000);
```

### Financial Operations
```java
// Total payroll
double totalPayroll = service.getTotalPayroll();

// Average salary
double avgSalary = service.getAverageSalary();

// Department statistics
Map<String, Double> deptStats = service.getDepartmentSalaryStats();
```

### Generating Reports
```java
// Employee list
ReportGenerator.generateEmployeeListReport(service);

// Salary report
ReportGenerator.generateSalaryReport(service);

// Department stats
ReportGenerator.generateDepartmentStats(service);

// Headcount
ReportGenerator.generateDepartmentHeadcount(service);
```

---

## Validation Examples

### Valid Inputs
```
Employee ID:    IT000001, HR000099, SA123456
Email:          john@company.com, jane.doe@example.org
Phone:          5551234567 or 555-123-4567
Salary:         50000, 100000.50, 1000000
Names:          John, Mary, O'Brien
```

### Invalid Inputs (Will Throw Exceptions)
```
Employee ID:    it000001 (lowercase), IT00001 (wrong length)
Email:          john@, @company.com, john.company (missing parts)
Phone:          123, 555-12-3456 (wrong format), abc (non-numeric)
Salary:         -5000 (negative), -1 (negative)
```

---

## Exception Handling

### Handle Employee Not Found
```java
try {
    Employee emp = service.getEmployee("INVALID");
} catch (EmployeeException e) {
    System.out.println("Error: " + e.getMessage());
}
```

### Handle Invalid Input
```java
try {
    service.addEmployee("invalid_id", "John", "Doe", "bad-email", 
                       "123", "IT", "Dev", 50000, 
                       LocalDate.now(), "Address");
} catch (InvalidInputException e) {
    System.out.println("Validation error: " + e.getMessage());
}
```

### Generic Exception Handling
```java
try {
    service.addEmployee(...);
} catch (EmployeeException e) {
    logger.error("Employee operation failed", e);
    // Handle error
}
```

---

## Class Hierarchy & Relationships

```
Employee (implements Serializable, Comparable<Employee>)
    ↓
EmploymentStatus (enum)
    ├── ACTIVE
    ├── INACTIVE
    ├── ON_LEAVE
    └── TERMINATED

EmployeeException (extends Exception)
    └── InvalidInputException (extends EmployeeException)

EmployeeRepository
    └── Internal: HashMap<String, Employee>
    └── Internal: List<String> auditLog

EmployeeService
    └── Uses: EmployeeRepository
    └── Throws: EmployeeException, InvalidInputException

EmployeeManagementApp
    └── Uses: EmployeeService
    └── Uses: ReportGenerator
    └── Uses: DataGenerator
    └── Uses: ValidationUtil
```

---

## Common Tasks

### Task 1: Add 5 Employees
```java
EmployeeService service = new EmployeeService(new EmployeeRepository());

for (int i = 1; i <= 5; i++) {
    service.addEmployee(
        String.format("IT%06d", i),
        "Employee" + i,
        "Test",
        "emp" + i + "@company.com",
        String.format("555-%03d-%04d", i, i*1000),
        "IT",
        "Developer",
        80000 + (i * 10000),
        LocalDate.of(2020 + i, 1, 1),
        "Address " + i
    );
}
```

### Task 2: Display All Employees with Salary
```java
for (Employee emp : service.getAllEmployees()) {
    System.out.printf("%s | %s | $%.2f%n", 
        emp.getEmployeeId(), 
        emp.getFullName(), 
        emp.getSalary());
}
```

### Task 3: Find Employees in Department
```java
String dept = "IT";
service.getEmployeesByDepartment(dept).forEach(emp -> {
    System.out.println(emp.getFullName() + " - " + emp.getPosition());
});
```

### Task 4: Update Employee Status
```java
service.updateEmployeeStatus("IT000001", EmploymentStatus.ON_LEAVE);
```

### Task 5: Delete and Audit
```java
service.deleteEmployee("IT000001");
service.getAuditLog().forEach(System.out::println);
```

---

## File Modification Guide

### To Add New Feature: Example - Leave Days
```java
// 1. Add to Employee model
public class Employee {
    private int leaveDaysUsed;  // Add this field
    
    public int getLeaveDaysUsed() { return leaveDaysUsed; }
    public void setLeaveDaysUsed(int days) { this.leaveDaysUsed = days; }
}

// 2. Add to Service
public class EmployeeService {
    public void recordLeave(String employeeId, int days) 
            throws EmployeeException {
        Employee emp = repository.findById(employeeId);
        emp.setLeaveDaysUsed(emp.getLeaveDaysUsed() + days);
        repository.save(emp);
    }
}

// 3. Add to UI Menu
case 9:
    recordLeave();
    break;

// 4. Add menu option
private void recordLeave() throws EmployeeException {
    String empId = getStringInput("Employee ID: ");
    int days = getIntInput("Leave days: ");
    employeeService.recordLeave(empId, days);
}
```

---

## Database Integration Path (Future)

### Step 1: Create Repository Interface
```java
public interface IEmployeeRepository {
    void save(Employee emp);
    Employee findById(String id);
    List<Employee> findAll();
    // ... other methods
}
```

### Step 2: Implement In-Memory (Current)
```java
public class InMemoryRepository implements IEmployeeRepository {
    // Current implementation
}
```

### Step 3: Implement Database
```java
public class JpaRepository implements IEmployeeRepository {
    private EntityManager em;
    // Implement using JPA/Hibernate
}
```

### Step 4: Update Service
```java
public class EmployeeService {
    private IEmployeeRepository repository;
    
    public EmployeeService(IEmployeeRepository repository) {
        this.repository = repository;
    }
    // No changes needed to service logic!
}
```

---

## Testing Guide

### Run All Tests
```bash
mvn test
```

### Run Specific Test Class
```bash
mvn test -Dtest=EmployeeServiceTest
```

### Run Specific Test Method
```bash
mvn test -Dtest=EmployeeServiceTest#testAddEmployee
```

### Generate Coverage Report
```bash
mvn clean test jacoco:report
```

### View Coverage
```
target/site/jacoco/index.html
```

---

## Performance Optimization Tips

### For Large Datasets (1000+ employees)
```java
// Use indexed search
Map<String, List<Employee>> departmentIndex = new HashMap<>();
// Pre-index by department for faster lookups

// Use pagination
List<Employee> page = getAllEmployees()
    .stream()
    .skip(pageNum * pageSize)
    .limit(pageSize)
    .collect(Collectors.toList());
```

### Memory Optimization
```java
// Use StringBuilder for string concatenation in loops
StringBuilder sb = new StringBuilder();
for (Employee emp : allEmployees) {
    sb.append(emp.toString()).append("\n");
}
String result = sb.toString();
```

---

## Logging Configuration

### Current SLF4J Configuration
```
Uses SimpleLogger - logs to console
Level: INFO

To change level, modify pom.xml:
<maven.compiler.source>11</maven.compiler.source>
```

### Future: Add Logback Configuration
```xml
<!-- Add logback-classic dependency -->
<dependency>
    <groupId>ch.qos.logback</groupId>
    <artifactId>logback-classic</artifactId>
    <version>1.2.11</version>
</dependency>

<!-- Create logback.xml in src/main/resources -->
```

---

## Troubleshooting

### Maven not found
```powershell
# Install Maven or check PATH
mvn -version

# If not installed, download from maven.apache.org
```

### Compilation errors
```bash
# Clean and rebuild
mvn clean compile

# Check Java version
java -version  # Should be 11+
```

### Test failures
```bash
# Run with verbose output
mvn test -X

# Run single test
mvn test -Dtest=EmployeeServiceTest
```

### Application won't start
```bash
# Check main class
mvn exec:java -Dexec.mainClass="com.company.ems.ui.EmployeeManagementApp" -X

# Verify all dependencies downloaded
mvn dependency:resolve
```

---

## Code Quality Checklist

- [ ] Code follows Java naming conventions
- [ ] Comments added for complex logic
- [ ] All methods have proper documentation
- [ ] Exception handling is comprehensive
- [ ] Input validation is performed
- [ ] No hardcoded values (use constants)
- [ ] No null pointer exceptions possible
- [ ] Unit tests written and passing
- [ ] No unused imports
- [ ] Code is properly formatted

---

## Environment Setup (Windows)

### Prerequisites Check
```powershell
# Check Java
java -version

# Check Maven
mvn -version

# Check Git (optional)
git --version
```

### First Time Setup
```powershell
# Clone or navigate to project
cd c:\Users\prath\java\EmployeeManagementSystem

# Download dependencies
mvn clean install

# Verify setup
mvn verify
```

---

## Advanced Usage

### Using Streams API
```java
// Find employees with salary > 100k
List<Employee> highEarners = service.getAllEmployees()
    .stream()
    .filter(emp -> emp.getSalary() > 100000)
    .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
    .collect(Collectors.toList());

// Count employees per department
Map<String, Long> headcount = service.getAllEmployees()
    .stream()
    .collect(Collectors.groupingBy(
        Employee::getDepartment,
        Collectors.counting()
    ));
```

### Custom Comparisons
```java
// Sort by name
Collections.sort(employees, 
    Comparator.comparing(Employee::getLastName));

// Sort by salary then name
Comparator<Employee> comp = 
    Comparator.comparingDouble(Employee::getSalary)
              .thenComparing(Employee::getFirstName);
Collections.sort(employees, comp);
```

---

## Git Commands (If Using Version Control)

```bash
# Initialize repo
git init

# Add files
git add .

# First commit
git commit -m "Initial commit: Employee Management System"

# Create branch for new feature
git checkout -b feature/new-feature

# Merge back to main
git checkout main
git merge feature/new-feature
```

---

## Documentation Maintenance

### Update README when:
- Adding new features
- Changing system requirements
- Modifying command syntax

### Update ARCHITECTURE.md when:
- Changing design patterns
- Adding new packages/layers
- Modifying data structures

### Update this guide when:
- Adding new commands
- Creating common tasks
- Discovering troubleshooting tips

---

## Contact & Support

**Issues with project?**
1. Check QUICKSTART.md
2. Check README.md
3. Check ARCHITECTURE.md
4. Review this guide

**Want to extend?**
1. Follow coding standards
2. Add unit tests
3. Update documentation
4. Test thoroughly

---

**Last Updated:** November 15, 2025
**Version:** 1.0.0
**Maintainer:** Your Company Inc.
