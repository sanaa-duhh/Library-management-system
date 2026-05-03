# Library Management System

A full-stack web application for managing books and authors, built with Spring Boot, Spring Data JPA, and JSP.

---

## Tech Stack

| Layer | Technology |
|---|---|
| Backend | Java 17, Spring Boot 3.3.5, Spring MVC |
| Persistence | Spring Data JPA, Hibernate, H2 (in-memory) |
| Frontend | JSP, JSTL, custom CSS |
| Validation | Jakarta Bean Validation |
| Testing | JUnit 5, Mockito |
| Build | Maven (Maven Wrapper) |

---

## Getting Started

**Prerequisites:** Java 17+

```bash
# Clone / navigate to the project
cd library-management

# Make the Maven wrapper executable (first time only)
chmod +x mvnw

# Run the app
./mvnw spring-boot:run
```

Open `http://localhost:8080` in your browser.

> The app uses an in-memory H2 database — no database setup required. Sample data is seeded automatically on startup.

---

## Features

- **Authors** — Create, view, edit, and search authors (name, email, nationality, birth year)
- **Books** — Create, view, and edit books (title, genre, published year, ISBN, author)
- **Books list** — Uses an INNER JOIN JPQL query to display book + author details together
- **Validation** — Server-side field validation with inline error messages
- **H2 Console** — Available at `http://localhost:8080/h2-console` for development inspection

---

## Project Structure

```
src/
├── main/
│   ├── java/com/bits/library/
│   │   ├── controller/        # MVC controllers (Author, Book, Home)
│   │   ├── entity/            # JPA entities (Author, Book)
│   │   ├── repository/        # Spring Data JPA repositories
│   │   ├── service/           # Service interfaces + implementations
│   │   ├── dto/               # BookAuthorDTO for JOIN query results
│   │   ├── exception/         # Global exception handler, custom exceptions
│   │   └── DataSeeder.java    # Seeds sample data on startup
│   ├── resources/
│   │   └── application.properties
│   └── webapp/
│       ├── WEB-INF/views/     # JSP pages (home, authors, books, error)
│       └── css/style.css
└── test/
    └── java/com/bits/library/
        ├── repository/        # Repository integration tests
        └── service/           # Service unit tests (Mockito)
```

---

## H2 Database Console

| Field | Value |
|---|---|
| URL | `http://localhost:8080/h2-console` |
| JDBC URL | `jdbc:h2:mem:librarydb` |
| Username | `sa` |
| Password | *(leave blank)* |

---

## Running Tests

```bash
./mvnw test
```
