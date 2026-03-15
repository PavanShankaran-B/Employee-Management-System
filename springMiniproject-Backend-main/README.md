Employee Management System (Spring Boot)

Project Overview

This project is a **Spring Boot REST API** for managing employee data.
It allows users to perform **CRUD operations (Create, Read, Update, Delete)** on employees stored in a **MySQL database**.

The project follows the **layered architecture** used in most Spring Boot backend applications.
---
Features

* Add a new employee
* Retrieve all employees
* Retrieve employee by ID
* Update employee details
* Delete employee
* Exception handling for employee not found
* RESTful API design
---
Technologies Used

* Java
* Spring Boot
* Spring Web
* Spring Data JPA
* MySQL
* Maven
---
Project Structure
```
springMiniproject-Backend
│
├── src
│   ├── main
│   │   ├── java/com/sol/empmgt
│   │   │   ├── controller
│   │   │   │   └── EmployeeController.java
│   │   │   │
│   │   │   ├── model
│   │   │   │   └── Employee.java
│   │   │   │
│   │   │   ├── repo
│   │   │   │   └── IEmployeeRepository.java
│   │   │   │
│   │   │   ├── exception
│   │   │   │   └── EmployeeNotFoundException.java
│   │   │   │
│   │   │   └── EmployeeMgtAppApplication.java
│   │   │
│   │   └── resources
│   │       └── application.properties
│   │
│   └── test
│       └── java/com/sol/empmgt
│           └── EmployeeMgtAppApplicationTests.java
│
└── pom.xml
```

---
Component Description

Controller Layer

`EmployeeController.java`

Handles incoming HTTP requests and exposes REST endpoints for employee operations.

Example endpoints:

* GET employees
* POST new employee
* PUT update employee
* DELETE employee
---
Model Layer

`Employee.java`

Represents the **Employee entity** and maps to the database table using JPA annotations.
---
Repository Layer

`IEmployeeRepository.java`

Extends **JpaRepository** to perform database operations such as:

* save()
* findAll()
* findById()
* deleteById()
---
Exception Handling

`EmployeeNotFoundException.java`

Handles cases where an employee ID does not exist in the database.
---
Main Application

`EmployeeMgtAppApplication.java`

This is the **Spring Boot main class** used to start the application.
---
Database Configuration

Configure database in:

```
src/main/resources/application.properties
```

Example:

```
spring.datasource.url=jdbc:mysql://localhost:3306/employeedb
spring.datasource.username=root
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```
---
Running the Application

Run using Maven

```
mvn spring-boot:run
```

Or run the main class

```
EmployeeMgtAppApplication.java
```

Application will start at:

```
http://localhost:8080
```
---
API Endpoints

Get All Employees

```
GET /employees
```

Get Employee by ID

```
GET /employees/{id}
```

Add New Employee

```
POST /employees
```

Example Request Body

```
{
  "name": "John",
  "designation": "Developer",
  "salary": 50000
}
```
Update Employee

```
PUT /employees/{id}
```
Delete Employee

```
DELETE /employees/{id}
```
---
Testing APIs

You can test the APIs using:

* Postman
* Thunder Client (VS Code)
* Browser (for GET APIs)

Example:

```
http://localhost:8080/employees
```
---
Learning Outcome

This project demonstrates:

* Spring Boot project structure
* REST API development
* CRUD operations
* MySQL database integration
* Exception handling in Spring Boot
---
Author

Pavan Shankaran B
