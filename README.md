# Lost and Found Enterprise Web Application
## Project Description

The Lost and Found Enterprise Web Application is a web-based system developed using Spring Boot 
and MySQL for a municipal authority.

The system follows a layered enterprise architecture 
and implements role-based access control (RBAC) to ensure secure 
and controlled access to functionality. 

---

## 1. System Requirements

The following software must be installed on the host machine:

- **Java Development Kit (JDK)**: Version 17 or higher
- **Apache Maven**: Version 3.8 or higher
- **MySQL Server**: Version 8 or higher
- **Web Browser**: Google Chrome or Mozilla Firefox
- **Integrated Development Environment (IDE)**: IntelliJ IDEA (recommended)

---

## 2. Backend Dependencies (Managed via Maven)

All backend dependencies are declared and managed in the `pom.xml` file.

### Core Framework
- `spring-boot-starter-web` – RESTful web services and MVC support
- `spring-boot-starter-data-jpa` – ORM and database interaction
- `spring-boot-starter-thymeleaf` – Server-side rendering for UI
- `spring-boot-starter-validation` – Input validation

### Security
- `spring-boot-starter-security` – Authentication and authorization
- BCrypt Password Encoder – Secure password hashing

### Database
- MySQL Connector/J – MySQL database connectivity
- Hibernate ORM – JPA implementation

### Utilities
- Lombok – Reduces boilerplate code (getters, setters, constructors)

---

## 3. Frontend Technologies

- **Thymeleaf** – Server-side HTML templating engine
- **Tailwind CSS** – Utility-first CSS framework for responsive UI design

---

## 4. Build & Dependency Management

- **Maven** is used for:
    - Dependency management
    - Project build lifecycle
    - Packaging the application into an executable JAR

---

## 5. Security Requirements

- Role-Based Access Control (RBAC) using Spring Security
- Secure password storage using BCrypt hashing
- Restricted access to admin endpoints
- Session-based authentication

---

## Application Configuration

The application is configured using the application.properties file.

### Server Configuration

The application runs on port 8080:

server.port=8080

Application Name
spring.application.name=Lost-and-Found

### Database Configuration

The system uses a MySQL database named lost_and_found:

spring.datasource.url=jdbc:mysql://localhost:3306/lost_and_found?serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

JPA / Hibernate Configuration

Hibernate is used as the JPA provider, with automatic schema updates enabled:

spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.format_sql=true

---

## How to Run the Application
### Step 1: Prerequisites

Ensure the following software is installed:

Java JDK 17 or higher

Apache Maven

MySQL Server 8+

### Step 2: Create the Database

Create the required MySQL database:

CREATE DATABASE lost_and_found;

### Step 3: Configure Database Credentials

If necessary, update the following values in application.properties:

spring.datasource.username

spring.datasource.password

### Step 4: Run the Application

From the project root directory, execute:

mvn spring-boot:run


Alternatively, run the main Spring Boot application class directly from your IDE.

### Step 5: Access the Application

Open a web browser and navigate to:

http://localhost:8080