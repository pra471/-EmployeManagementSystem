# Quick Start Guide

## Build & Run in 3 Steps

### Step 1: Build with Maven
```powershell
cd c:\Users\prath\java\EmployeeManagementSystem
mvn clean install
```

### Step 2: Run the Application
```powershell
mvn exec:java -Dexec.mainClass="com.company.ems.ui.EmployeeManagementApp"
```

### Step 3: Load Sample Data
When the app starts, choose option `1` to load 10 pre-configured employees.

## Sample Menu Workflow

```
1. Load Sample Data           ← Start here
3. View All Employees         ← See all employees
4. Search Employee            ← Find specific employee
7. Generate Reports           ← Create reports
0. Exit                        ← Close app
```

## What's Included

✓ **15 Java Classes** - Well-organized, production-ready code
✓ **Unit Tests** - 10 test cases for validation
✓ **Complete Documentation** - README, quick start, and code comments
✓ **Sample Data** - 10 employees across 5 departments
✓ **Advanced Features** - Reports, audit logs, validation

## Employee ID Examples

```
IT000001  - Senior Developer
IT000002  - Junior Developer
HR000001  - HR Manager
FI000001  - Financial Analyst
SA000001  - Sales Manager
MG000001  - CEO
```

## Key Features to Try

### 1. Add New Employee
```
ID Format: AABBCCCC (e.g., IT000099)
Email: user@company.com
Phone: 555-123-4567 or 5551234567
```

### 2. Search Employees
- By Employee ID
- By Department (IT, HR, Finance, Sales, Management)
- By Position (Developer, Manager, Analyst, etc.)

### 3. Generate Reports
- Employee List (formatted table)
- Salary Report (sorted by salary)
- Department Statistics (total payroll per dept)
- Department Headcount (employee count per dept)

## Project Structure

```
EmployeeManagementSystem/
├── pom.xml (Maven configuration)
├── README.md (Full documentation)
├── QUICKSTART.md (This file)
├── src/main/java/com/company/ems/
│   ├── model/ (Employee, EmploymentStatus)
│   ├── service/ (Business logic)
│   ├── repository/ (Data access)
│   ├── exception/ (Custom exceptions)
│   ├── util/ (Validation, Reports, Data Generator)
│   └── ui/ (Interactive menu application)
└── src/test/java/ (Unit tests)
```

## Company-Grade Features

✓ Input validation (email, phone, ID format)
✓ Exception handling with custom exception types
✓ Audit logging for compliance
✓ Department-wise analytics
✓ Payroll calculations
✓ Professional UI with formatted reports
✓ Data persistence during session
✓ Unit test coverage

## System Requirements

- Java 11 or higher
- Maven 3.6 or higher
- Windows/Linux/Mac

## Troubleshooting

**Q: Maven command not found?**
A: Ensure Maven is installed: `mvn -version`

**Q: "Cannot find symbol" errors?**
A: Run `mvn clean install` first

**Q: Test failures?**
A: Run: `mvn test -Dtest=EmployeeServiceTest`

## Next Steps

1. Build the project: `mvn clean install`
2. Run the app: `mvn exec:java -Dexec.mainClass="com.company.ems.ui.EmployeeManagementApp"`
3. Load sample data (option 1)
4. Explore features (options 2-7)

---
**Status**: ✓ Production-Ready
**Version**: 1.0.0
**Company**: Your Company Inc.
