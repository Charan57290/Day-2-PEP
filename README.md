# Spring Boot Workspace - Day 2

## Overview
Day 2 covers Thymeleaf server-side templating, database-connected login systems, input validation, and global exception handling in Spring Boot.

---

## Projects

### 1. databaseconnection
**What it is:** A complete user login and registration web application using Spring Boot, MySQL, and Thymeleaf.

**What the code does:**
- `User` entity is stored in a MySQL `users` table via JPA
- `UserRepository` provides a custom query method `findByUsernameAndPassword()`
- `LoginController` handles:
  - `GET /` â†’ renders the login page
  - `POST /login` â†’ validates credentials against the database
  - `GET /register` â†’ renders the registration page
  - `POST /register` â†’ validates inputs and saves new users
- `LoginLog` entity stores every login attempt (username, timestamp, SUCCESS/FAILED) in `login_logs` table
- On successful login, the welcome page displays the full login history table
- `DatabaseconnectionApplication` seeds a default `admin / Admin@123` user if DB is empty

**Validation Rules (from assignment):**
- Username: letters and spaces only (no numbers or special characters)
- Password: 4â€“16 characters, must contain at least 1 capital letter, 1 number, 1 special character

**Key Concepts:**
- `@Entity`, `@Table`, `JpaRepository` - JPA database mapping
- `@Controller`, `@GetMapping`, `@PostMapping` - MVC web controllers
- Thymeleaf templates (`login.html`, `register.html`, `welcome.html`)
- `CommandLineRunner` - runs code on application startup
- `LocalDateTime` - stores login timestamps
- Regex validation using `String.matches()`

---

### 2. Exception
**What it is:** A Spring Boot project demonstrating global exception handling using `@ControllerAdvice`.

**What the code does:**
- `Student` is a plain Java model class with `id` and `name` fields
- `StudentController` exposes `GET /students/{id}` endpoint
- If the student ID is not found, it throws a `StudentNotFoundException`
- `GlobalExceptionHandler` catches the exception globally using `@ExceptionHandler`
- Returns a clean `404 NOT FOUND` HTTP response with a meaningful message

**Key Concepts:**
- `@ControllerAdvice` - intercepts exceptions across all controllers
- `@ExceptionHandler` - handles a specific exception type
- `ResponseEntity` - wraps the HTTP response with status code + body
- Custom exception class extending `RuntimeException`

---

### 3. Thymeleaf
**What it is:** A Spring Boot project demonstrating Thymeleaf as a server-side template engine.

**What the code does:**
- `LoginController` handles a login form submission
- Uses `Model` to pass data (username, error messages) from controller to HTML templates
- `login.html` - displays a login form; shows error message on failed login
- `welcome.html` - shows a personalised welcome message using Thymeleaf expressions

**Key Concepts:**
- `th:text` - renders dynamic text in HTML from the model
- `th:if` - conditional rendering in templates
- `@Controller` vs `@RestController` - returns view names instead of JSON
- `Model.addAttribute()` - passes data to Thymeleaf templates
- `spring.thymeleaf.cache=false` - enables hot-reload of templates during development
