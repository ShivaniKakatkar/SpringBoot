# Servlet CRUD

## Introduction

Servlet CRUD is a Java web application that demonstrates basic CRUD (Create, Read, Update, and Delete) operations using Java Servlets. It follows a simple Model-Service-Servlet architecture to organize the application.

## Technologies Used

- Java
- Java Servlets
- Maven
- Apache Tomcat

## CRUD Operations

- **Create:** Add new user records.
- **Read:** Retrieve user details.
- **Update:** Modify existing user information.
- **Delete:** Remove user records.

## Project Structure

```text
04-ServletCRUD/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com.ServletCrud/
│   │   │       ├── Model/
│   │   │       │   └── User.java
│   │   │       ├── service/
│   │   │       │   └── UserService.java
│   │   │       ├── servlet/
│   │   │       │   └── UserServlet.java
│   │   │       └── Main.java
│   │   │
│   │   └── resources/
│   │
│   └── test/
│
├── pom.xml
└── README.md
```

## Project Components

- **Model:** `User.java` represents the user data.
- **Service:** `UserService.java` handles user-related business logic.
- **Servlet:** `UserServlet.java` handles HTTP requests and responses.
- **Main:** `Main.java` contains the application's main entry point.
- **pom.xml:** Manages project dependencies using Maven.

## Key Features

- Perform basic CRUD operations.
- Handle HTTP requests using Servlets.
- Organize application logic using separate classes.
- Manage dependencies using Maven.

## Conclusion

This project demonstrates how Java Servlets can be used to build web applications and perform CRUD operations. It provides a basic understanding of request handling and separation of application logic.