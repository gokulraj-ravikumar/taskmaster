# TaskMaster API

![Java](https://img.shields.io/badge/Java-21-blue)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.x-brightgreen)
![Maven](https://img.shields.io/badge/Maven-3-red)
![MySQL](https://img.shields.io/badge/MySQL-8.0-orange)
![JWT](https://img.shields.io/badge/JWT-Auth-black)

TaskMaster is a backend API for a collaborative task tracking system. It allows users to manage individual tasks, form teams, assign work, and communicate through comments.

## Features

* **Authentication:** Secure user registration and login using JWT (JSON Web Tokens).
* **Task Management:** Complete CRUD operations for tasks (Title, Description, Due Date, Status).
* **Search & Filter:** Find tasks by keyword or filter by current status (OPEN, IN_PROGRESS, COMPLETED).
* **Collaboration:** Create teams, add team members, and assign tasks to different users.
* **Comments:** Add comments and URL attachments to specific tasks for team communication.

## Tech Stack

* **Language:** Java 21
* **Framework:** Spring Boot 3.5.x
* **Security:** Spring Security & JJWT
* **Database:** MySQL
* **ORM:** Spring Data JPA / Hibernate
* **Tools:** Maven, Lombok

## Local Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/gokulraj-ravikumar/taskmaster.git
   cd taskmaster
   ```

2. **Database Configuration**
   Create a database in MySQL named `at_taskmaster`.
   ```sql
   CREATE DATABASE at_taskmaster;
   ```
   Update the `src/main/resources/application.yaml` file with your MySQL username and password if they differ from the defaults.

3. **Environment Variables**
   Set the following environment variable on your machine for JWT signing (or let it fallback to the default in the yaml file for testing purposes):
   ```bash
   JWT_SECRET=your_super_secret_key_here
   ```

4. **Run the Application**
   Run the project via your IDE or use the Maven wrapper:
   ```bash
   ./mvnw spring-boot:run
   ```
   The server will start on http://localhost:8080.

## API Endpoints Overview

All endpoints (except `/api/auth/**`) require a valid JWT token passed in the `Authorization` header as a Bearer token.

### Auth & Users
* `POST /api/auth/register` - Register a new account
* `POST /api/auth/login` - Authenticate and receive JWT
* `POST /api/auth/logout` - Logout (Client-side token removal)
* `GET /api/users/profile` - Get logged-in user profile
* `PUT /api/users/profile` - Update user profile

### Tasks
* `POST /api/tasks` - Create a new task
* `GET /api/tasks` - View all tasks assigned to the current user
* `PUT /api/tasks/{id}` - Update a task
* `DELETE /api/tasks/{id}` - Delete a task
* `PATCH /api/tasks/{id}/complete` - Mark task as completed
* `PATCH /api/tasks/{id}/assign?assigneeEmail={email}` - Assign task to another user
* `GET /api/tasks/filter?status={status}` - Filter tasks by status
* `GET /api/tasks/search?keyword={keyword}` - Search tasks by title or description

### Teams
* `POST /api/teams/create` - Create a new team
* `POST /api/teams/add-member?teamId={id}&memberEmail={email}` - Add a user to a team
* `GET /api/teams` - View all teams

### Comments
* `POST /api/tasks/{taskId}/comments` - Add a comment/attachment to a task
* `GET /api/tasks/{taskId}/comments` - View all comments for a task
