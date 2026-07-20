# Clinic Appointment & Billing System

## Overview

This project is a full-stack **Clinic Appointment and Billing System** developed as a demonstration of modern enterprise application development practices.

The application provides secure authentication, patient management, appointment scheduling, invoicing, payment processing, and dashboard reporting.

---

# Technology Stack

## Backend

* Java 17
* Spring Boot 4
* Spring Security
* JWT Authentication
* SQL Server
* Spring Data JPA (Hibernate)
* MapStruct
* Lombok
* Maven
* Swagger / OpenAPI
* expiration access token: 30 MIN
* expiration refresh token: 7 DAYS

## Frontend

* Angular 19 (Standalone Components)
* SCSS
* PrimeNG
* PrimeFlex
* RxJS
* Angular Reactive Forms
* Angular Router
* HTTP Interceptors

---

# Project Features

## Authentication

* JWT Authentication
* Refresh Token
* Role-based Authorization
* Secure REST APIs

## Patient Management

* Create Patient
* Update Patient
* Soft Delete Patient
* Search Patients
* Medical History
* Insurance Information

## Appointment Management

* Book Appointment
* Cancel Appointment
* Reschedule Appointment
* Prevent Double Booking
* Calendar View
* Search & Pagination

## Billing

* Create Invoice
* Update Invoice
* Multiple Invoice Items
* VAT Calculation
* Discount Calculation
* Payment Status

## Payments

* Register Payments
* Payment History
* Full Payments

## Dashboard

* Today's Appointments
* Total Patients
* Total Revenue
* Unpaid Invoices

---

# Project Architecture

The project follows a layered architecture.

```text
Angular 19 (PrimeNG)
        │
        ▼
REST API
        │
        ▼
Controllers
        │
        ▼
Services
        │
        ▼
Repositories
        │
        ▼
SQL Server
```

Backend layers:

* Controllers
* Services
* DTOs
* Mappers (MapStruct)
* Repositories
* Entities
* Exception Handling
* Validation
* Security
* Logging
* Logs

Frontend architecture:

* Standalone Components
* Lazy Loaded Feature Modules
* Shared Components
* Core Services
* HTTP Interceptors
* Route Guards
* Reactive Forms

---

# Database

Main tables:

* Roles
* Users
* Patients
* Appointments
* Invoices
* Invoice Items
* Payments

The database includes:

* Primary Keys
* Foreign Keys
* Constraints
* Indexes
* Audit Columns
* Soft Delete
* Transactions

---

# Setup Instructions

## Backend

### Requirements

* Java 17
* Maven 3.9+
* SQL Server

### Steps

1. Clone the repository.

2. Create a SQL Server database.

```sql
CREATE DATABASE clinic;
```

3. Update the database connection in:

```text
src/main/resources/application.yml
```

Example:

```yaml
spring:
  datasource:
    url: jdbc:sqlserver://localhost:1433;databaseName=clinic;encrypt=true;trustServerCertificate=true
    username: YOUR_SQL_USERNAME
    password: YOUR_SQL_PASSWORD
```

4. Execute the provided SQL scripts to create all tables.

5. Run the application.

```bash
mvn spring-boot:run
```

Backend will start on:

```text
http://localhost:5500
```

---

## Frontend

### Requirements

* Node.js 20+
* npm
* Angular CLI 19

Install dependencies:

```bash
npm install
```

Run the Angular application:

```bash
ng serve
```

Frontend will start on:

```text
http://localhost:4200
```

---

# Swagger Documentation

After starting the backend, the API documentation is available at:

**http://localhost:5500/swagger-ui/index.html**

---

# Default Login Credentials

Use the following account to access the application:

| Username | Password |
| -------- | -------- |
| admin    | 123      |

---

# Security

The backend uses:

* Spring Security
* JWT Access Token
* Refresh Token
* HTTP Authorization Header
* Role-based Authorization

The frontend includes:

* Authentication Guard
* JWT Interceptor
* Refresh Token Interceptor
* Global Error Handling
* Loading Indicator

---

# Assumptions Made

* Each user has **one role**.
* Soft delete is used instead of permanently deleting business data.
* Invoice totals (subtotal, VAT, discount, and grand total) are calculated on the backend to ensure data integrity.
* Appointment overlap validation is enforced on the backend.
* Payments cannot exceed the remaining invoice balance.
* Paid invoices are treated as immutable and should not be modified.
* SQL Server is the target database.
* Authentication is based on JWT tokens with refresh token support.
* The application is intended for a single clinic environment.

---

# Future Improvements

* Email Appointment Reminders
* File Upload for Medical Documents
* Localization (Arabic / English)
* PDF Invoice Generation
* Excel Export
* Dashboard Charts
* Doctor Working Hours
* Holiday Management
* Notification Center

---

## Author: Ahmed Eid

Developed using:

* Spring Boot 4
* Java 17
* Angular 19
* PrimeNG 19
* SQL Server

as a full-stack clinic management application demonstrating enterprise application architecture and modern development best practices.
