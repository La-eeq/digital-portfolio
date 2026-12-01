# Student Task and Study Planner

A full-stack application for students to organise academic tasks, deadlines and progress.

## Technology

- Frontend: React, Vite and plain CSS
- Backend: Java 21, Spring Boot, Spring Security and Spring Data JPA
- Database: MySQL 8

## Features

- Student registration and login
- JWT-based authentication
- Create, view, update and delete personal tasks
- Due dates, priority levels and task status
- Filter tasks by status and priority
- Responsive dashboard

## Project structure

- `backend/` – Spring Boot REST API
- `frontend/` – React application
- `database/` – database setup script

## Local setup

### 1. Database

Create a MySQL database and user, or use the provided SQL script:

```sql
SOURCE database/schema.sql;
```

### 2. Backend

Set environment variables before starting the backend:

- `DB_URL` – for example `jdbc:mysql://localhost:3306/student_task_planner`
- `DB_USERNAME` – your MySQL username
- `DB_PASSWORD` – your MySQL password
- `JWT_SECRET` – a secret of at least 32 characters

Then run:

```bash
cd backend
./mvnw spring-boot:run
```

On Windows, use `mvnw.cmd spring-boot:run`. If the Maven wrapper is not present, use an installed Maven version with `mvn spring-boot:run`.

The API runs on port 8080.

### 3. Frontend

```bash
cd frontend
npm install
npm run dev
```

The Vite development server runs on port 5173 and proxies API requests to the backend.

## API overview

- `POST /api/auth/register`
- `POST /api/auth/login`
- `GET /api/tasks`
- `POST /api/tasks`
- `PUT /api/tasks/{id}`
- `DELETE /api/tasks/{id}`

Task endpoints require a valid bearer token.

## Configuration and security

Do not commit database passwords or production JWT secrets. Use environment variables. For deployment, configure HTTPS, a strong secret, production database credentials, and an explicit CORS origin.

## Development status

This repository contains the application source and setup instructions. Record implementation progress, screenshots and test results only after carrying out and verifying those activities.
