# SkillSwap – A Skill Exchange Platform

**Learn Something. Teach Something. Exchange Skills.**

## About the Project

SkillSwap is a Java-based REST API application that allows users to share their skills, learn new skills from others, and exchange knowledge.

The application provides user registration, login, skill management, skill matching, exchange requests, and feedback functionality.

## Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- Hibernate
- Maven
- Lombok
- Postman

## Features

1. **User Registration** – Create a new account.
2. **User Login** – Verify user credentials.
3. **Skill Management** – Add, view, update, and delete skills.
4. **Skill Matching** – Find users who can teach skills you want to learn.
5. **Exchange Requests** – Send, receive, accept, reject, and complete skill exchange requests.
6. **Feedback System** – Submit and view feedback.

## Project Structure

```text
SkillSwap
├── src/main/java
│   └── com/skillswap/skillswap
│       ├── config
│       ├── controller
│       ├── dto
│       ├── entity
│       ├── repository
│       └── service
├── src/main/resources
│   └── application.properties
├── pom.xml
└── README.md
```

## Database Configuration

1. Create a MySQL database named `skillswap_db`.
2. Configure your database username and password using environment variables.
3. Run the Spring Boot application.

## How to Run

1. Clone the repository.
2. Open the project in VS Code or IntelliJ IDEA.
3. Configure MySQL credentials.
4. Run `SkillswapApplication.java`.
5. Use Postman to test the REST APIs.

## API Testing

Postman is used to test the REST API endpoints.

Base URL:

`http://localhost:8080`

## Future Improvements

- Frontend integration
- Secure authentication using JWT
- Deployment to a cloud platform

## Author

Developed as a Java Spring Boot project.