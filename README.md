# Employee Management System

A simple **Employee Management System** built with **Java 21, Spring Boot 3.5.5, Spring Data JPA, H2 Database, Maven, and JUnit**.  
This project demonstrates **RESTful API development, database integration, logging, and testing**.

---

## Features
- Add, update, delete, and view employees (CRUD APIs)
- REST API with Spring Boot
- In-memory **H2 Database** for quick setup
- **Spring Data JPA** for ORM
- **SLF4J + Logback** for logging
- **JUnit & Mockito** for testing
- Maven build & dependency management

---

## Tech Stack
- **Java 21**
- **Spring Boot 3.5.5**
- **Spring Data JPA**
- **H2 Database**
- **Maven**
- **JUnit & Mockito**
- **Tomcat (embedded)**

---

## API Endpoints

### Employees
- `GET /employees` → Fetch all employees
- `GET /employees/{id}` → Fetch employee by ID
- `POST /employees` → Add new employee
- `PUT /employees/{id}` → Update employee 
- `DELETE /employees/{id}` → Delete employee
  Example JSON:
  ```json
  {
    "name": "Samarth",
    "role": "Engineer",
    "salary": 70000
  }

---

## 💾 Database
- Uses **H2 in-memory DB**
- Auto-creates schema from entities
- Access H2 console at:  
  [http://localhost:8080/h2-console](http://localhost:8080/h2-console)

**JDBC URL:** `jdbc:h2:mem:testdb`  
**User:** `sa`  
**Password:** *(blank)*

---

## Testing
- Unit tests with **JUnit 5**
- Mocking with **Mockito**
- Integration tests for REST endpoints

---

## How to Run

### Clone the repository:
```bash
git clone https://github.com/samarth-V17/employee-management.git
.git
cd employee-management
```

### Build and run using Maven:
```bash
mvn spring-boot:run
```

### Application runs on:
```bash
http://localhost:8080
```
---

## Project Structure
```bash
employee-management/
 ├── src/main/java/com/example/employee_management
 │    ├── controller   # REST controllers
 │    ├── service      # Business logic
 │    ├── repository   # JPA repositories
 │    └── model        # Entities
 ├── src/test/java/com/example/employee_management
 │    └── tests        # Unit & integration tests
 ├── pom.xml           # Maven build config
 └── README.md

```
