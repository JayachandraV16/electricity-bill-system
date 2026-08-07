# ⚡ Electricity Bill Management System

A backend REST API built using Spring Boot for managing electricity billing operations.

The application enables customer management, bill generation, payment processing, and outstanding bill tracking while following a layered architecture (Controller → Service → Repository) with Spring Data JPA.

## 🏗️ Architecture

```
            Client / Postman
                    │
             REST API Controller
                    │
             Service Layer
                    │
           Spring Data JPA
                    │
              H2 Database
```

## Tech Stack

- Java 21
- Spring Boot 3.2
- Spring Data JPA
- Maven
- H2 Database
- REST APIs
- 
## Features
- Customer Management (Add, View, Update, Delete)
- Bill Generation (Units × Rate per Unit)
- Payment Processing (Full & Partial payments)
- Outstanding dues tracking
- Global Exception Handling
  
electricity-bill-system/
│
├── controller/
├── service/
├── repository/
├── entity/
├── dto/
├── exception/
├── config/
└── ElectricityBillSystemApplication.java
## API Endpoints

### Customer APIs
- POST   /api/customers          - Add customer
- GET    /api/customers          - Get all customers
- GET    /api/customers/{id}     - Get customer by ID
- PUT    /api/customers/{id}     - Update customer
- DELETE /api/customers/{id}     - Delete customer

### Bill APIs
- POST   /api/bills/generate     - Generate bill
- GET    /api/bills              - Get all bills
- GET    /api/bills/{id}         - Get bill by ID
- GET    /api/bills/customer/{id}- Get bills by customer
- GET    /api/bills/outstanding/{id} - Get outstanding bills

### Payment APIs
- POST   /api/payments/pay       - Pay a bill
- GET    /api/payments/bill/{id} - Get payments for bill
- GET    /api/payments/{id}      - Get payment by ID

## How to Run
1. Clone the repository
2. Open in IntelliJ IDEA
3. Run ElectricityBillSystemApplication.java
4. Access H2 Console at http://localhost:8080/h2-console
5. Test APIs using Postman

## Future Improvements

- JWT Authentication
- Role-based Access Control
- MySQL/PostgreSQL support
- Docker Deployment
- Swagger Documentation
