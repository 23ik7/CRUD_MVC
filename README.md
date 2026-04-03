# Spring Boot MVC CRUD Demo

A simple Employee Directory CRUD application built with Spring Boot, Spring MVC, Thymeleaf, Spring Data JPA, and MySQL.

## Features

- List employees
- Add a new employee
- Update an employee
- Delete an employee

## Tech Stack

- Java 17
- Spring Boot 3.3.0
- Spring MVC + Thymeleaf
- Spring Data JPA
- MySQL
- Maven (wrapper included)

## Prerequisites

- JDK 17
- MySQL 8+
- Git (optional, for version control)

## 1) Database Setup

Run the SQL script:

- `sql-scripts/employee-directory.sql`

This creates the `employee_directory` database, the `employee` table, and sample rows.

## 2) Configure application.properties (important)

Create or edit:

- `src/main/resources/application.properties`

Use values for your local MySQL instance. Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_directory
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password

```

### Keep credentials out of Git

This project ignores local config via `.gitignore` entries for:

- `src/main/resources/application.properties`
- `src/main/resources/application-*.properties`

If `application.properties` was already tracked in Git, untrack it once:

```bash
git rm --cached src/main/resources/application.properties
git commit -m "Stop tracking local application.properties"
```

## 3) Run the app

From the project root:

```bash
./mvnw spring-boot:run
```

Then open:

- `http://localhost:8080/`

The root page redirects to:

- `http://localhost:8080/employees/list`

## Main Endpoints

- `GET /employees/list` - list employees
- `GET /employees/showFormForAdd` - add form
- `GET /employees/showFormForUpdate?employeeId={id}` - update form
- `POST /employees/save` - create/update employee
- `GET /employees/delete?employeeId={id}` - delete employee

## Build and Test

```bash
./mvnw test
./mvnw clean package
```

## Project Structure

- `src/main/java/com/crud/mvc/springboot/thymeleafdemo/` - application code
- `src/main/resources/templates/employees/` - Thymeleaf templates
- `src/main/resources/static/index.html` - redirect to employee list
- `sql-scripts/employee-directory.sql` - DB bootstrap script

