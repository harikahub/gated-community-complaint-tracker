# Gated Community Complaint Tracker

## Project Overview

Gated Community Complaint Tracker is a web-based complaint management application developed using Java, Spring Boot, Thymeleaf, Hibernate JPA, MySQL, and Maven.

The application helps residents of a gated community register complaints, track complaint status, and receive updates from the administration team. Administrators can manage complaints and update their status efficiently.

---

## Features

### Resident Module

* User Registration
* User Login
* Submit Complaint
* View Complaint Status
* Edit Complaint
* Cancel Complaint
* Complaint History
* Logout

### Admin Module

* Admin Login
* View All Complaints
* Update Complaint Status
* Manage Complaints
* Logout

---

## Technologies Used

* Java
* Spring Boot
* Thymeleaf
* Hibernate JPA
* MySQL
* Maven
* HTML
* CSS
* Git & GitHub

---

## Database

### Database Name

complaint_tracker

### Table: users

Columns:

* user_id
* name
* email
* password

### Table: complaints

Columns:

* complaint_id
* category
* description
* urgency
* status
* created_date
* user_user_id

---

## Complaint Status Flow

Pending → In Progress → Resolved

---

## Project Structure

src/main/java

* controller
* entity
* repository
* service

src/main/resources

* templates

  * register.html
  * login.html
  * dashboard.html
  * complaint.html
  * my-complaints.html
  * edit-complaint.html
  * admin-login.html
  * admin-dashboard.html

---

## Database Setup

Create the MySQL database before running the application:

CREATE DATABASE complaint_tracker;

Configure the database credentials in application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/complaint_tracker

spring.datasource.username=root

spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update

spring.jpa.show-sql=true

---

## Prerequisites

* Java JDK 17 or above
* Maven
* MySQL Server
* Eclipse / Spring Tool Suite (STS) / IntelliJ IDEA

---

## Run the Project

1. Clone the repository.
2. Import the project as a Maven Project in Eclipse.
3. Create the database complaint_tracker in MySQL.
4. Configure MySQL username and password in application.properties.
5. Right-click the project and select Maven → Update Project.
6. Run the Spring Boot Application.
7. Open the application in browser:

http://localhost:8080

---

## Author

Harika Akula

---

## About

Gated Community Complaint Tracker is a Spring Boot based web application that allows residents to register complaints, track complaint status, and manage complaints in a gated community. Administrators can monitor and update complaint status in real time. This project demonstrates backend development, database integration, Spring Boot architecture, and web application development using Thymeleaf and Hibernate JPA.
