# User Management System

CRUD application built with Spring Boot, Spring Data JPA (Hibernate), MySQL, JavaScript and Bootstrap 5.3.

## API

| Method | URL | Action |
|---|---|---|
| POST | /api/users | Create a user |
| GET | /api/users | View all users |
| GET | /api/users/{id} | View a user by ID |
| PUT | /api/users/{id} | Update a user |
| DELETE | /api/users/{id} | Delete a user |

Request body for POST and PUT (can be tested in Postman):

```json
{ "name": "Test User", "email": "test@example.com" }
```

## Run

1. Install Java 17 or newer, Maven and MySQL.
2. Set the `DB_PASSWORD` environment variable to your MySQL password.
3. Run `mvn spring-boot:run` (or run `UserManagementApplication` from your IDE).
4. Open http://localhost:8080

## Layers

Controller → Service → Repository → MySQL
