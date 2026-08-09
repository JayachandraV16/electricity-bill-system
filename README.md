# ⚡ Electricity Bill Management System

A backend REST API built using Spring Boot for managing electricity billing operations.

The application enables customer management, bill generation, payment processing, and outstanding bill tracking while following a layered architecture (Controller → Service → Repository) with Spring Data JPA.

## Architecture
![Architecture Diagram](docs/architecture-diagram.svg)
## Entity Relationship Diagram
```mermaid
erDiagram
    CUSTOMER ||--o{ BILL : generates
    BILL ||--o{ PAYMENT : receives
    CUSTOMER {
        long id PK
        string name
        string address
        string meterNumber
    }
    BILL {
        long id PK
        long customer_id FK
        double units
        double ratePerUnit
        double totalAmount
        double outstandingAmount
        date billDate
    }
    PAYMENT {
        long id PK
        long bill_id FK
        double amountPaid
        string paymentType
        date paymentDate
    }
```

## Bill Generation Flow
```mermaid
sequenceDiagram
    participant C as Client
    participant Ctrl as BillController
    participant Svc as BillService
    participant Repo as BillRepository
    participant DB as H2 Database
    C->>Ctrl: POST /api/bills/generate
    Ctrl->>Svc: generateBill(customerId, units)
    Svc->>Svc: amount = units * ratePerUnit
    Svc->>Repo: save(bill)
    Repo->>DB: INSERT bill row
    DB-->>Repo: saved entity
    Repo-->>Svc: Bill
    Svc-->>Ctrl: BillResponseDTO
    Ctrl-->>C: 201 Created
```

## Payment Processing Flow
```mermaid
sequenceDiagram
    participant C as Client
    participant Ctrl as PaymentController
    participant Svc as PaymentService
    participant BRepo as BillRepository
    participant PRepo as PaymentRepository
    C->>Ctrl: POST /api/payments/pay
    Ctrl->>Svc: processPayment(billId, amount)
    Svc->>BRepo: findById(billId)
    BRepo-->>Svc: Bill
    alt amount == outstanding
        Svc->>Svc: mark bill as fully paid
    else amount < outstanding
        Svc->>Svc: reduce outstandingAmount
    end
    Svc->>PRepo: save(payment)
    Svc->>BRepo: save(updated bill)
    Svc-->>Ctrl: PaymentResponseDTO
    Ctrl-->>C: 200 OK
```
## Package Structure
![Package Structure](docs/package_structure_and_exception_handling.svg)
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
