1. Project Objective
   The main objective of this project is to build a simple backend system for managing financial records.
   It is designed to demonstrate backend concepts such as API creation, data storage, business logic, and access control.
   The project simulates how a finance dashboard backend works in real applications.

2. Technologies Used
   Java
   Spring Boot
   Spring Data JPA
   H2 In-Memory Database
   REST APIs
   Postman for testing

3. Project Architecture
   The project follows a layered architecture.
   It is divided into:
   Controller Layer → Handles API requests and responses
   Service Layer → Contains business logic and calculations
   Repository Layer → Manages database operations
   Security Layer → Handles role-based request access
   This structure keeps the code clean and maintainable.

4. Features Implemented
   Create new financial records
   View all financial records
   Dashboard summary API
   Total income calculation
   Total expense calculation
   Net balance calculation
   Role-based access control
   H2 database persistence
   Automatic table creation using JPA

5. Financial Record Details

Each financial record contains:

Amount
Type (Income / Expense)
Category
Date
Notes
This data is stored in the database and used for dashboard calculations.

6. Role-Based Access Control
   The project uses a custom Spring Boot interceptor.
   Access is controlled using the X-Role request header.
   ADMIN role can create new financial records.
   VIEWER role can only access read APIs.
   If a viewer tries to create data, the system returns 403 Forbidden.
   This ensures backend-level security.

7. Dashboard Summary Logic
   The dashboard API is the main business logic part of this project.
   All records are fetched from the database.
   Using Java Streams, records are filtered into:
   Income records
   Expense records
   The amount values are summed separately.
   Final response includes:
   Total Income
   Total Expense
   Net Balance

8. Database Persistence
   H2 in-memory database is used for simplicity.
   Tables are automatically created from entity classes.
   No manual SQL table creation is required.
   Data can be viewed using the H2 console.

9. API Endpoints
   POST /api/records → Create financial record
   GET /api/records → Get all records
   GET /api/records/dashboard → Get dashboard summary

10. Conclusion
    This project demonstrates the core backend skills required for a finance dashboard system.
    It focuses on clean architecture, business logic, role-based access control, and data persistence.
    The implementation is intentionally kept simple and structured to show backend engineering fundamentals clearly.