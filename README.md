# Job Tracker API

A RESTful API for tracking job applications, built with Spring Boot and JWT Security.

## Tech Stack
- Java 21
- Spring Boot 3.5
- Spring Security 6 + JWT
- MySQL + Hibernate/JPA
- Lombok

## Getting Started

1. Clone the repo
2. Copy `src/main/resources/application.properties.example` 
   to `src/main/resources/application.properties`
3. Fill in your database credentials and JWT secret
4. Run the app

## API Endpoints

### Auth
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/v1/auth/register | Register new user |
| POST | /api/v1/auth/login | Login user |

### Jobs (requires JWT token)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/v1/jobs | Create a job |
| GET | /api/v1/jobs | Get all jobs |
| GET | /api/v1/jobs/{id} | Get job by id |
| PUT | /api/v1/jobs/{id} | Update a job |
| DELETE | /api/v1/jobs/{id} | Delete a job |
