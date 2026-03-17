# Spring Boot OAuth JSP + React Pharma Dashboard

## Overview

Backend: Spring Boot 2.7.15  
Frontend: React (Create React App)  
Database: PostgreSQL

Features:
- OAuth2 login 
- Role-based access (plant, manager, head, admin)
- JSP + REST APIs
- PostgreSQL persistence
- React dashboard with simulated telemetry and role guards

---

## Prerequisites

- Java 17+
- Maven 3.8+
- Node.js 18+
- PostgreSQL (local or Docker)
- Optional: Docker

---

## PostgreSQL (Docker)

```bash
docker run --name pharma-pg -e POSTGRES_DB=pharma -e POSTGRES_USER=postgres -e POSTGRES_PASSWORD=postgres -p 5432:5432 -d postgres:15



## Project Structure

```
springboot-oauth-jsp
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── example
│   │   │           └── app
│   │   │               ├── Application.java
│   │   │               ├── config
│   │   │               │   └── SecurityConfig.java
│   │   │               ├── controller
│   │   │               │   ├── HomeController.java
│   │   │               │   └── OAuthController.java
│   │   │               ├── model
│   │   │               │   └── UserRole.java
│   │   │               └── service
│   │   │                   └── UserService.java
│   │   ├── resources
│   │   │   ├── application.properties
│   │   │   └── templates
│   │   │       └── error.html
│   │   └── webapp
│   │       └── WEB-INF
│   │           └── jsp
│   │               ├── home.jsp
│   │               ├── login.jsp
│   │               └── access-denied.jsp
├── pom.xml
└── README.md
```

## Setup Instructions

1. **Clone the repository**:
   ```
   git clone <repository-url>
   cd springboot-oauth-jsp
   ```

2. **Build the project**:
   ```
   mvn clean install
   ```

3. **Run the application**:
   ```
   mvn spring-boot:run
   ```

4. **Access the application**:
   Open your web browser and navigate to `http://localhost:8080`.

or local DB
application.properties:
spring.datasource.url=jdbc:postgresql://localhost:5432/pharma
spring.datasource.username=postgres
spring.datasource.password=postgres


Spring Boot (backend)
Build

cd /path/to/springboot-oauth-jsp
mvn clean install

Run

mvn spring-boot:run


Important properties
spring.main.allow-circular-references=true
spring.jpa.hibernate.ddl-auto=update
spring.mvc.view.prefix=/WEB-INF/jsp/
spring.mvc.view.suffix=.jsp
OAuth client credentials: google, github in application.properties


Endpoints


GET /api/users
GET /api/roles
GET /api/machines
GET /api/plants
GET /api/products
GET /api/status
GET /oauth/login → redirect to provider
GET /access-denied

Data model + seed
User (email, password, role, name, plant, avatar, dept, roles)
Role (keyName, label, color, bg, views)
Machine (id, name, plant, model, capacity, commissionYear, serialNo)

Seed script in DataInitializer:

4 demo users
4 roles
6 machines

Security
SecurityConfig:

antMatchers("/oauth/**", "/login", "/api/**").permitAll()
antMatchers("/admin/**").hasRole("ADMIN")
antMatchers("/user/**").hasAnyRole("USER","ADMIN")
OAuth2 user service maps email + roles

## Usage

- Navigate to the login page to authenticate using OAuth.
- After logging in, you will be redirected to the home page.
- Access control is enforced based on user roles.

React App
Getting Started with Create React App
This front-end is bootstrapped with Create React App.

Install

cd /path/to/react-app
npm install

Run
npm start


Open: http://localhost:3000

React Auth (JWT-simulated)
login validation with demo credentials
token in localStorage
token expiry check
session persistence until token expiration


## License

This project is licensed under the MIT License. See the LICENSE file for details.