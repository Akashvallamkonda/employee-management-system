# Employee Management System

A RESTful backend application built with **Spring Boot**, **Hibernate/JPA**, and **MySQL** to manage employee records and department details.

---

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Backend Framework | Spring Boot 3.2 |
| ORM | Hibernate / JPA |
| Database | MySQL 8 |
| API | REST API |
| Build Tool | Maven |
| Language | Java 17 |
| API Testing | Postman |
| Version Control | Git |

---

## Project Structure

```
employee-management-system/
├── src/main/java/com/akash/ems/
│   ├── controller/
│   │   ├── EmployeeController.java     # REST endpoints for Employee
│   │   └── DepartmentController.java   # REST endpoints for Department
│   ├── entity/
│   │   ├── Employee.java               # Employee JPA Entity
│   │   └── Department.java             # Department JPA Entity
│   ├── repository/
│   │   ├── EmployeeRepository.java     # JPA Repository for Employee
│   │   └── DepartmentRepository.java   # JPA Repository for Department
│   ├── service/
│   │   ├── EmployeeService.java        # Service Interface
│   │   ├── EmployeeServiceImpl.java    # Service Implementation
│   │   ├── DepartmentService.java
│   │   └── DepartmentServiceImpl.java
│   ├── exception/
│   │   ├── ResourceNotFoundException.java
│   │   └── GlobalExceptionHandler.java # Centralized error handling
│   ├── dto/
│   │   └── EmployeeDTO.java
│   └── EmployeeManagementSystemApplication.java
├── src/main/resources/
│   └── application.properties
└── pom.xml
```

---

## Features

- Add, update, delete, and search employee records
- Manage department data (CRUD operations)
- RESTful API with proper HTTP status codes
- Input validation with meaningful error messages
- Centralized exception handling
- Search employees by name, email, or keyword
- Filter employees by department or salary range
- Layered architecture: Controller → Service → Repository

---

## API Endpoints

### Employee APIs

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/employees` | Create a new employee |
| GET | `/api/employees` | Get all employees |
| GET | `/api/employees/{id}` | Get employee by ID |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |
| GET | `/api/employees/search?keyword=xyz` | Search employees |
| GET | `/api/employees/department/{deptId}` | Get by department |
| GET | `/api/employees/salary?min=30000&max=80000` | Get by salary range |

### Department APIs

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/departments` | Create a department |
| GET | `/api/departments` | Get all departments |
| GET | `/api/departments/{id}` | Get department by ID |
| PUT | `/api/departments/{id}` | Update department |
| DELETE | `/api/departments/{id}` | Delete department |

---

## How to Run

### Prerequisites
- Java 17+
- MySQL 8+
- Maven 3.8+

### Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/akashvallamkonda/employee-management-system.git
   cd employee-management-system
   ```

2. **Create the MySQL database**
   ```sql
   CREATE DATABASE ems_db;
   ```

3. **Update `application.properties`**
   ```properties
   spring.datasource.username=your_mysql_username
   spring.datasource.password=your_mysql_password
   ```

4. **Build and run**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

5. **Test the API**
   - Base URL: `http://localhost:8080`
   - Import the Postman collection (if provided) or test manually

---

## Sample API Request

**Create Employee:**
```json
POST /api/employees
{
  "firstName": "Akash",
  "lastName": "Vallamkonda",
  "email": "akash@example.com",
  "phone": "9876543210",
  "designation": "Java Developer",
  "salary": 50000,
  "department": { "id": 1 }
}
```

**Response:**
```json
{
  "id": 1,
  "firstName": "Akash",
  "lastName": "Vallamkonda",
  "email": "akash@example.com",
  "designation": "Java Developer",
  "salary": 50000
}
```

---

## Author

**Akash Vallamkonda**
- GitHub: [github.com/akashvallamkonda](https://github.com/akashvallamkonda)
- LinkedIn: [linkedin.com/in/akashvallamkonda](https://linkedin.com/in/akashvallamkonda)
