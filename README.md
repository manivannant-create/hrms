# HRMS

This is a Human Resource Management System (HRMS) web application built with Spring Boot and a modern frontend.

## Features

- User Authentication (JWT)
- Leave Management
- Work From Home (WFH) Management
- Attendance Management
- Admin Module

## Technologies Used

- **Backend:** Java 17+, Spring Boot 3.x, Spring Security, JWT
- **Frontend:** HTML5, CSS3, JavaScript, Bootstrap, jQuery, FullCalendar
- **Database:** MySQL 8.x
- **Build Tool:** Maven

## Getting Started

### Prerequisites

- Java 17+
- Maven
- MySQL 8.x

### Installation

1. **Clone the repository:**
   ```bash
   git clone https://github.com/your-username/hrms.git
   ```
2. **Create the database:**
   - Create a new MySQL database named `hrms`.
3. **Configure the application:**
   - Open `src/main/resources/application.properties` and update the database connection properties:
     ```properties
     spring.datasource.url=jdbc:mysql://localhost:3306/hrms
     spring.datasource.username=your-username
     spring.datasource.password=your-password
     ```
4. **Run the application:**
   ```bash
   mvn spring-boot:run
   ```
   The application will be running at `http://localhost:8080`.

## API Documentation

A Postman collection is available in the root of the project: `HRMS.postman_collection.json`. You can import this collection into Postman to test the APIs.
