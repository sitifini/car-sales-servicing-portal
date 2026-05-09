# Car Sales and Servicing Portal

## Overview

The Car Sales and Servicing Portal is a full-stack web application developed as part of an MSc Software Engineering project. 
The system enables customers to browse available vehicles, create bookings for test drives or servicing appointments, 
and manage their bookings through a secure online platform. Administrators can manage vehicle listings, bookings, categories,
and user accounts through a dedicated administration dashboard.

The project was developed using:

* Angular (Frontend)
* Spring Boot (Backend)
* PostgreSQL (Database)

---

# Technologies Used

## Frontend

* Angular
* TypeScript
* HTML
* SCSS

## Backend

* Java 21
* Spring Boot
* Spring Security
* Spring Data JPA
* Hibernate
* JWT Authentication

## Database

* PostgreSQL

## Testing

* JUnit 5
* Mockito
* JaCoCo

## Version Control

* Git
* GitHub

---

# Project Structure

```text id="qgmnfq"
carsalesandservicingportal/
│
├── Backend
│
└── Frontend
```

* `Backend` contains the Spring Boot API
* `Frontend` contains the Angular application

Both applications must be run separately.

---

# Prerequisites

Before running the project, ensure the following software is installed:

* Java 21
* Node.js and npm
* PostgreSQL
* Git

---

# Getting the Project

## Clone the Repository

Open a terminal and run:

```bash id="dddrup"
git clone <repository-url>
```

Navigate into the project folder:

```bash id="d5h4g2"
cd carsalesandservicingportal
```

---

# Database Setup

## Step 1: Create PostgreSQL Database

Open PostgreSQL and run:

```sql id="xj0k5r"
CREATE DATABASE carsalesdb;
```

---

## Step 2: Configure Database Connection

Open:

```text id="saz0ho"
Backend/src/main/resources/application.properties
```

Update the following values:

```properties id="z3sy2s"
spring.datasource.url=jdbc:postgresql://localhost:5432/carsalesdb
spring.datasource.username=postgres
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
```

---

# Important Note About Database Tables

The database tables are automatically created when the backend application starts because Hibernate is configured with:

```properties id="z22d8f"
spring.jpa.hibernate.ddl-auto=update
```

No manual SQL table creation scripts are required.

---

# Running the Backend

## Step 1: Open Terminal in Backend Folder

Navigate to:

```bash id="wh0hn0"
cd Backend
```

---

## Step 2: Start Spring Boot Application

Run:

```bash id="1yvzw7"
.\mvnw spring-boot:run
```

The backend will start on:

```text id="hn8a6d"
http://localhost:8080
```

---

# Running the Frontend

## Step 1: Open Another Terminal

Navigate to:

```bash id="uj2nn1"
cd Frontend
```

---

## Step 2: Install Dependencies

Run:

```bash id="q3m8xv"
npm install
```

---

## Step 3: Start Angular Application

Run:

```bash id="4j3oqh"
ng serve
```

The frontend will start on:

```text id="o7jddg"
http://localhost:4200
```

Open the application in a browser:

```text id="5e4zjx"
http://localhost:4200
```

---

# Initial Application Setup

The application requires at least one administrator account.

---

# Creating an Administrator Account

## Step 1: Register a Normal User

Register a user account through the frontend application.

Example:

```text id="w1ux3v"
Email: admin@example.com
Password: password123
```

---

## Step 2: Promote User to Administrator

Open PostgreSQL and run:

```sql id="1wgrqa"
UPDATE users
SET user_role = 'ADMIN'
WHERE user_email = 'admin@example.com';
```

The account can now access the Admin Dashboard.

---

# Main Features

## Customer Features

* User registration
* User login
* Password hashing using BCrypt
* JWT authentication
* Browse available vehicles
* Filter vehicles by category
* Create bookings
* View personal bookings
* Receive notifications

## Administrator Features

* Add vehicle categories
* Add vehicles
* Update vehicle status
* Remove vehicles logically
* View all bookings
* Update booking statuses
* Manage user account statuses
* Role-based access control

---

# Security Features

* JWT-based authentication
* Password hashing with BCrypt
* Role-based authorization
* Protected API endpoints
* Angular route protection
* Account activation and deactivation

---

# Testing

The project includes:

* Unit testing using JUnit 5 and Mockito
* Code coverage reporting using JaCoCo

Run tests using:

```bash id="eqt87g"
.\mvnw.cmd test
```

Generate JaCoCo report using:

```bash id="gb6lqy"
.\mvnw.cmd verify
```

Open the coverage report:

```text id="3v7hlm"
target/site/jacoco/index.html
```

---

# Future Improvements

* Email and SMS integration
* Vehicle image uploads
* Advanced filtering and search
* Booking reminders
* Analytics dashboards

---

# Author

Stephen Chama

