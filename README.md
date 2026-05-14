# Neon Ark Capstone

Spring Boot + PostgreSQL + Java CLI capstone project for the Neon Ark Creature Management System.

This project was developed as part of the Modern Programming course at Austin Community College. The system simulates an internal creature management platform used by the fictional Neon Ark Initiative to manage creatures, habitats, feeding schedules, observations, and administrative records.

The project follows a CLI-first architecture where the Java CLI client communicates with a Spring Boot backend exclusively through HTTP requests.

---

# Project Structure

```text
NeonArkCapstone
├── backend
└── NeonArkCLI
```

## Backend

The backend is built using:

* Java 17
* Spring Boot
* PostgreSQL
* Spring Data JPA
* Flyway migrations
* REST APIs

The backend is responsible for:

* Managing creature records
* Handling feeding schedules
* Managing observations
* Managing admin users
* Database persistence
* Validation and business rules

## CLI Client

The frontend is a vanilla Java CLI application.

The CLI communicates with the backend using:

* HTTP GET
* HTTP POST
* HTTP PUT
* HTTP DELETE

The CLI provides a menu-driven operational interface for interacting with the Neon Ark system.

---

# Features

## Creature Operations

* List all creatures
* View creature by ID
* Register new creature
* Rename creature
* Remove creature using soft delete

## Observation System

* View all observations for a creature

## Feeding Schedule System

* Find creatures by feeding time

## Admin Features

* View all system users

---

# Technologies Used

## Backend

* Java 17
* Spring Boot
* Spring Data JPA
* PostgreSQL
* Flyway
* Maven

## CLI

* Vanilla Java
* Java HttpClient

## Development Tools

* IntelliJ IDEA
* Git
* GitHub
* Postman / Browser testing

---

# Database

The project uses PostgreSQL as the database.

Database schema creation and seed data are managed using Flyway migrations.

Example entities:

* Creatures
* Habitats
* Feeding Schedules
* Observations
* Users
* Roles

---

# API Routes

## Creature Routes

```text
GET    /api/creatures
GET    /api/creatures/{id}
POST   /api/creatures
PUT    /api/creatures/{id}/name
DELETE /api/creatures/{id}
```

## Observation Routes

```text
GET /api/creatures/{id}/observations
```

## Feeding Routes

```text
GET /api/feedings?time={HH:MM}
```

## Admin Routes

```text
GET /api/admin/users
```

---

# How to Run the Backend

## 1. Start PostgreSQL

Make sure PostgreSQL is running locally.

## 2. Open Backend Project

Open the `backend` folder in IntelliJ IDEA.

## 3. Configure Database

Update `application.properties` if needed.

Example:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/neonark
spring.datasource.username=postgres
spring.datasource.password=yourpassword
```

## 4. Run BackendApplication

Run:

```text
BackendApplication.java
```

The backend server should start on:

```text
http://localhost:8080
```

---

# How to Run the CLI

## 1. Open NeonArkCLI Project

Open the `NeonArkCLI` folder in IntelliJ IDEA.

## 2. Run Main.java

Run:

```text
Main.java
```

The CLI menu should appear.

---

# CLI Menu

```text
=====================================
       NEON ARK CLI SYSTEM
=====================================

1. List all creatures
2. View creature by ID
3. Register new creature
4. Rename creature
5. Remove creature
6. View creature observations/notes
7. Find creatures by feeding time

--- Admin Only ---
8. View all system users

0. Exit
-------------------------------------
```

---

# Example Workflow

1. Start the backend server
2. Start the CLI application
3. Choose a menu option
4. CLI sends an HTTP request to the backend
5. Backend processes request and returns JSON response
6. CLI displays the result

---

# Software Engineering Concepts Demonstrated

This project demonstrates:

* Modular architecture
* Layered application structure
* Separation of concerns
* DTO usage
* Repository pattern
* RESTful API design
* CRUD operations
* Database persistence
* HTTP client/server communication
* Soft delete workflow
* Validation and exception handling

---

# Author

Sara Elbahri

Austin Community College
Modern Programming Caps
Professor: Jon-Mikel Pearson
