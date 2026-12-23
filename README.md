<div align="center">

# 🚀 Employee Management System

### A Microservices-Based Employee Management Platform

Manage employees, leave requests, work-from-home requests,
attendance and task assignments through a unified platform.

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.2.0-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![React](https://img.shields.io/badge/React-20232A?style=for-the-badge&logo=react)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-316192?style=for-the-badge&logo=postgresql&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-000000?style=for-the-badge&logo=jsonwebtokens)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven)
![Spring Cloud](https://img.shields.io/badge/Spring_Cloud-6DB33F?style=for-the-badge&logo=spring)

![Architecture](https://img.shields.io/badge/Architecture-Microservices-blue)
![Status](https://img.shields.io/badge/Status-In_Development-success)
![API](https://img.shields.io/badge/API-REST-orange)

---

[Overview](#-overview) •
[Features](#-features) •
[Architecture](#-system-architecture) •
[Tech Stack](#-technology-stack) •
[API Documentation](#-api-documentation) •
[Installation](#-installation--setup) •
[Roadmap](#-future-enhancements)

</div>

---

## 📖 Overview

The **Employee Management System (EMS)** is a full-stack
application designed to simplify employee management and
organizational operations.

The application follows a microservices architecture,
where employee management and task management operate
as independent services with separate databases.

Spring Cloud Netflix Eureka provides service registration
and discovery, while Spring Cloud API Gateway provides
a centralized entry point for frontend communication.

The system uses JWT-based authentication to protect
Employee Service APIs and RestClient for communication
between microservices.

---

## ✨ Features

| Module | Features |
|--------|----------|
| 👤 Employee Management | Create and retrieve employee records |
| 🔐 Authentication | Employee registration, login and JWT authentication |
| 🏖️ Leave Management | Apply, approve, reject and track leave requests |
| 🏠 Work From Home | Apply and manage WFH requests |
| 🕒 Attendance | View attendance records and working hours |
| 📋 Task Management | Create, assign, update and delete tasks |
| 📊 Dashboard | Centralized employee information and activity |
| 🌐 API Gateway | Single entry point for backend APIs |
| 🔍 Service Registry | Eureka-based service registration |
| 🔗 Service Communication | REST-based inter-service communication |

---

## 🏗️ System Architecture

```mermaid
flowchart TD

    UI["⚛️ React Frontend<br/>Port: 5173"]

    GW["🌐 API Gateway<br/>Port: 8080"]

    EMS["👤 Employee Service<br/>Port: 8082"]

    TASK["📋 Task Service<br/>Port: 8083"]

    EUREKA["🔍 Eureka Server<br/>Port: 8761"]

    DB1[("Employee Database<br/>PostgreSQL")]

    DB2[("Task Database<br/>PostgreSQL")]

    UI -->|HTTP Requests| GW

    GW -->|Employee APIs| EMS
    GW -->|Task APIs| TASK

    TASK -->|RestClient + JWT| EMS

    EMS --> DB1
    TASK --> DB2

    EMS -.->|Registration| EUREKA
    TASK -.->|Registration| EUREKA

    style UI fill:#20232a,color:#61dafb
    style GW fill:#2563eb,color:#fff
    style EMS fill:#16a34a,color:#fff
    style TASK fill:#ea580c,color:#fff
    style EUREKA fill:#7c3aed,color:#fff
    style DB1 fill:#336791,color:#fff
    style DB2 fill:#336791,color:#fff
```

### Architecture Highlights

- Independent Spring Boot microservices.
- Database-per-service architecture.
- Centralized API routing.
- Eureka service registration.
- JWT-based authentication.
- REST-based inter-service communication.
- React-based frontend.
- Separation of business responsibilities.

> **Note:** The API Gateway currently uses static routing.
> Eureka maintains the service registry, while dynamic
> routing and client-side load balancing are reserved
> for future enhancements.

---

## 🛠️ Technology Stack

### Backend

| Technology | Purpose |
|------------|---------|
| Java 17 | Core programming language |
| Spring Boot | Microservice development |
| Spring MVC | REST API development |
| Spring Data JPA | Database operations |
| Hibernate | Object-relational mapping |
| Spring Security | Authentication and authorization |
| JWT | Stateless authentication |
| RestClient | Inter-service HTTP communication |
| Netflix Eureka | Service registration and discovery |
| Spring Cloud Gateway | Centralized API routing |
| Maven | Dependency and build management |

### Frontend

| Technology | Purpose |
|------------|---------|
| React | User interface |
| Vite | Frontend development and build tooling |
| JavaScript | Application logic |
| Axios | HTTP API communication |
| HTML & CSS | Interface structure and styling |

### Database & Development Tools

| Technology | Purpose |
|------------|---------|
| PostgreSQL | Relational database |
| Postman | REST API testing |
| IntelliJ IDEA | Backend development |
| VS Code | Frontend development |
| Git | Version control |
| GitHub | Source code management |

---

## 🧩 Microservices Overview

<details open>
<summary><b>👤 Employee Management Service — Port 8082</b></summary>

<br>

The Employee Service manages employee-related business
operations and authentication.

### Responsibilities

- Employee creation and retrieval.
- Employee account registration.
- Login and JWT generation.
- Leave management.
- Work-from-home management.
- Attendance tracking.
- Employee dashboard.

### Database

`employee_management`

### Base URL

```text
http://localhost:8082
```

</details>

<details>
<summary><b>📋 Task Management Service — Port 8083</b></summary>

<br>

An independent microservice responsible for managing
employee task assignments.

### Responsibilities

- Create tasks.
- Assign tasks to existing employees.
- Retrieve all tasks.
- Retrieve employee-specific tasks.
- Update task status.
- Delete tasks.
- Verify employees through inter-service communication.

### Task Status

| Status | Description |
|--------|-------------|
| PENDING | Task assigned but not started |
| IN_PROGRESS | Task is currently being worked on |
| COMPLETED | Task successfully completed |

### Task Priority

| Priority | Description |
|----------|-------------|
| 🔴 HIGH | High-priority task |
| 🟡 MEDIUM | Medium-priority task |
| 🟢 LOW | Low-priority task |

### Database

`task_management`

### Base URL

```text
http://localhost:8083
```

</details>

<details>
<summary><b>🔍 Eureka Service Registry — Port 8761</b></summary>

<br>

Netflix Eureka maintains a centralized registry of
registered microservice instances.

### Responsibilities

- Automatic service registration.
- Service discovery.
- Service instance monitoring.
- Periodic heartbeat management.
- Maintaining service availability information.

### Eureka Dashboard

```text
http://localhost:8761
```

### Registered Services

| Service | Port |
|---------|------|
| Employee Service | 8082 |
| Task Service | 8083 |

</details>

<details>
<summary><b>🌐 API Gateway — Port 8080</b></summary>

<br>

Spring Cloud API Gateway acts as a centralized entry
point for frontend requests.

### Responsibilities

- Route requests to appropriate microservices.
- Provide a unified backend base URL.
- Forward HTTP requests and responses.
- Forward JWT Authorization headers.
- Simplify frontend integration.

### Routing Configuration

| Request Path | Destination |
|--------------|-------------|
| /api/auth/** | Employee Service |
| /api/employees/** | Employee Service |
| /api/leaves/** | Employee Service |
| /api/wfh/** | Employee Service |
| /api/attendance/** | Employee Service |
| /api/dashboard/** | Employee Service |
| /api/tasks/** | Task Service |

### Base URL

```text
http://localhost:8080
```

The current Gateway configuration uses static HTTP
routing without Spring Cloud LoadBalancer.

</details>

<details>
<summary><b>⚛️ React Frontend — Port 5173</b></summary>

<br>

The frontend provides a unified interface for accessing
employee management features.

### Modules

- Login and registration.
- Employee dashboard.
- Employee profile.
- Leave management.
- Work-from-home management.
- Attendance records.
- Task management.

All backend requests are designed to pass through
the API Gateway.

### Base URL

```text
http://localhost:5173
```

</details>

---

## 🔐 Authentication & Security

The Employee Service uses Spring Security and JSON Web
Tokens for stateless authentication.

### Employee Registration Workflow

Only employees who already exist in the employee
database are eligible to register.

```mermaid
flowchart TD

    A["Employee record created"]
    B["Employee submits registration"]
    C{"Employee exists?"}
    D{"Account already registered?"}
    E["Encode password using BCrypt"]
    F["Create user account"]
    G["Registration successful"]
    H["Reject registration"]

    A --> B
    B --> C

    C -->|Yes| D
    C -->|No| H

    D -->|Yes| H
    D -->|No| E

    E --> F
    F --> G

    style G fill:#16a34a,color:#fff
    style H fill:#dc2626,color:#fff
```

### JWT Authentication Workflow

```mermaid
sequenceDiagram

    participant U as Employee
    participant F as React Frontend
    participant G as API Gateway
    participant E as Employee Service
    participant D as PostgreSQL

    U->>F: Enter email and password
    F->>G: POST /api/auth/login
    G->>E: Forward login request
    E->>D: Retrieve user details
    D-->>E: User information
    E->>E: Validate credentials
    E->>E: Generate JWT token
    E-->>G: Authentication response
    G-->>F: Return JWT token

    F->>G: Request with Bearer token
    G->>E: Forward request and token
    E->>E: Validate JWT
    E-->>G: Protected resource
    G-->>F: API response
```

### Security Features

- JWT-based stateless authentication.
- BCrypt password encoding.
- Employee eligibility validation during registration.
- Protected Employee Service endpoints.
- JWT propagation between microservices.

> Independent authentication and authorization for
> all Task Service endpoints is a planned enhancement.
> API Gateway routing alone does not secure a service.

---

## 🔗 Inter-Service Communication

The Task Service communicates with the Employee Service
using Spring RestClient.

Before creating a task, the Task Service verifies
whether the assigned employee exists.

```mermaid
sequenceDiagram

    participant F as Frontend
    participant G as API Gateway
    participant T as Task Service
    participant E as Employee Service
    participant D as Task Database

    F->>G: POST /api/tasks + JWT
    G->>T: Forward task request

    T->>E: GET /api/employees/id + JWT
    E->>E: Validate JWT and employee

    alt Employee exists and request authorized
        E-->>T: Employee details
        T->>D: Save task
        D-->>T: Saved task
        T-->>G: Task response
        G-->>F: Task created
    else Invalid employee or unauthorized request
        E-->>T: Error response
        T-->>G: Request failed
        G-->>F: Error response
    end
```

### RestClient Configuration

```java
@Configuration
public class RestClientConfig {

    @Bean
    public RestClient restClient(
            @Value("${employee.service.url}") String url) {

        return RestClient.builder()
                .baseUrl(url)
                .build();
    }
}
```

### Employee Verification

```java
public EmployeeResponse getEmployeeById(
        Long employeeId, String token) {

    return restClient.get()
            .uri("/api/employees/{id}", employeeId)
            .header("Authorization", token)
            .retrieve()
            .body(EmployeeResponse.class);
}
```

### Benefits

- Loose coupling between microservices.
- Independent database management.
- Employee validation before task assignment.
- JWT forwarding to protected downstream APIs.
- Separation of business logic.

---

## 📡 API Documentation

All endpoints below can be accessed through the
configured API Gateway.

### Gateway Base URL

```text
http://localhost:8080
```

For protected endpoints, include the Authorization header:

```http
Authorization: Bearer YOUR_JWT_TOKEN
Content-Type: application/json
```

<details open>
<summary><b>🔐 Authentication APIs</b></summary>

<br>

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register an existing employee |
| POST | `/api/auth/login` | Authenticate employee |

### Register Employee

```http
POST /api/auth/register
```

```json
{
  "employeeCode": "EMP101",
  "email": "employee@example.com",
  "password": "Password@123"
}
```

### Login

```http
POST /api/auth/login
```

```json
{
  "email": "employee@example.com",
  "password": "Password@123"
}
```

</details>

<details>
<summary><b>👤 Employee APIs</b></summary>

<br>

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/employees` | Create employee |
| GET | `/api/employees` | Retrieve all employees |
| GET | `/api/employees/{id}` | Retrieve employee by ID |

### Create Employee

```http
POST /api/employees
```

```json
{
  "employeeCode": "EMP101",
  "name": "Adarsh",
  "email": "employee@example.com",
  "department": "IT",
  "designation": "Java Developer"
}
```

</details>

<details>
<summary><b>🏖️ Leave Management APIs</b></summary>

<br>

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/leaves/apply` | Apply for leave |
| GET | `/api/leaves/employee/{employeeId}` | Employee leave history |
| GET | `/api/leaves/balance/{employeeId}` | Check leave balance |
| PUT | `/api/leaves/{id}/approve` | Approve leave |
| PUT | `/api/leaves/{id}/reject` | Reject leave |

### Apply Leave

```json
{
  "employeeId": 1,
  "leaveType": "PAID_LEAVE",
  "fromDate": "2027-01-10",
  "toDate": "2027-01-12",
  "reason": "Personal work"
}
```

### Leave Types

- `PAID_LEAVE`
- `SICK_LEAVE`
- `CASUAL_LEAVE`

### Request Status

- `PENDING`
- `APPROVED`
- `REJECTED`

</details>

<details>
<summary><b>🏠 Work From Home APIs</b></summary>

<br>

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/wfh/apply` | Apply for WFH |
| GET | `/api/wfh/employee/{employeeId}` | Retrieve WFH history |
| PUT | `/api/wfh/{id}/approve` | Approve request |
| PUT | `/api/wfh/{id}/reject` | Reject request |

### Apply WFH

```json
{
  "employeeId": 1,
  "wfhDate": "2027-01-15",
  "reason": "Personal commitments"
}
```

</details>

<details>
<summary><b>🕒 Attendance APIs</b></summary>

<br>

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/attendance/employee/{employeeId}` | Retrieve attendance |
| GET | `/api/attendance/employee/{employeeId}/date?date=2027-01-10` | Attendance for a specific date |

Attendance APIs currently provide access to existing
attendance records and working-hour information.

</details>

<details>
<summary><b>📋 Task Management APIs</b></summary>

<br>

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/tasks` | Create and assign task |
| GET | `/api/tasks` | Retrieve all tasks |
| GET | `/api/tasks/{id}` | Retrieve task by ID |
| GET | `/api/tasks/employee/{employeeId}` | Employee-specific tasks |
| PUT | `/api/tasks/{id}/status` | Update task status |
| DELETE | `/api/tasks/{id}` | Delete task |

### Create Task

```http
POST /api/tasks
```

```json
{
  "title": "Develop REST API",
  "description": "Implement employee reporting API",
  "employeeId": 1,
  "priority": "HIGH",
  "dueDate": "2027-01-20"
}
```

### Update Task Status

```http
PUT /api/tasks/1/status
```

```json
{
  "status": "IN_PROGRESS"
}
```

</details>

<details>
<summary><b>📊 Dashboard API</b></summary>

<br>

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/dashboard/{employeeId}` | Employee dashboard |

### Dashboard Information

- Employee name and department.
- Employee designation.
- Leave balances.
- Pending leave requests.
- Pending WFH requests.
- Recent attendance records.
- Total working hours.

</details>

---

## 🗄️ Database Architecture

The application follows the **Database-per-Service**
design pattern.

Each business microservice manages its own database
and does not directly access another service's database.

```mermaid
flowchart LR

    E["Employee Service"]
    T["Task Service"]

    EDB[("employee_management")]
    TDB[("task_management")]

    E --> EDB
    T --> TDB

    T -->|REST API| E

    style E fill:#16a34a,color:#fff
    style T fill:#ea580c,color:#fff
    style EDB fill:#336791,color:#fff
    style TDB fill:#336791,color:#fff
```

### Conceptual Database Entities

| Employee Database | Task Database |
|-------------------|---------------|
| Employee | Task |
| User | |
| Leave | |
| Leave Balance | |
| WFH Request | |
| Attendance | |

The Task entity stores an employee ID as a reference.

Employee details are retrieved through the Employee
Service API rather than through cross-database joins.

### Task Entity Structure

```mermaid
erDiagram

    TASK {
        Long id PK
        String title
        String description
        Long employeeId
        String status
        String priority
        LocalDate dueDate
        LocalDateTime createdAt
    }
```

---

## 📂 Project Structure

Suggested repository organization:

```text
Employee-Management-System/
│
├── employee-service/
│   ├── src/main/java/
│   │   └── com/ems/
│   │       ├── controller/
│   │       ├── service/
│   │       ├── repository/
│   │       ├── entity/
│   │       ├── dto/
│   │       ├── security/
│   │       └── config/
│   ├── src/main/resources/
│   │   └── application.properties
│   └── pom.xml
│
├── task-service/
│   ├── src/main/java/
│   │   └── com/task/
│   │       ├── controller/
│   │       ├── service/
│   │       ├── repository/
│   │       ├── entity/
│   │       ├── dto/
│   │       ├── enums/
│   │       ├── client/
│   │       └── config/
│   ├── src/main/resources/
│   │   └── application.properties
│   └── pom.xml
│
├── service-registry/
│   ├── src/main/java/
│   ├── src/main/resources/
│   └── pom.xml
│
├── api-gateway/
│   ├── src/main/java/
│   ├── src/main/resources/
│   └── pom.xml
│
├── frontend/
│   ├── src/
│   ├── public/
│   ├── package.json
│   └── .env
│
└── README.md
```

Each Spring Boot service is an independent Maven project.

---

## ⚙️ Installation & Setup

### Prerequisites

Make sure the following software is installed:

- Java JDK 17 or compatible version.
- Maven.
- PostgreSQL.
- Node.js and npm.
- Git.
- Postman.

### 1️⃣ Clone Repository

```bash
git clone <YOUR_REPOSITORY_URL>
cd Employee-Management-System
```

### 2️⃣ Create PostgreSQL Databases

```sql
CREATE DATABASE employee_management;

CREATE DATABASE task_management;
```

### 3️⃣ Configure Employee Service

Update the Employee Service `application.properties`.

```properties
spring.application.name=employee-service

server.port=8082

spring.datasource.url=jdbc:postgresql://localhost:5432/employee_management
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

eureka.client.register-with-eureka=true
eureka.client.fetch-registry=true
eureka.client.service-url.defaultZone=http://localhost:8761/eureka/
eureka.instance.prefer-ip-address=true
```

Retain the existing JWT configuration and provide
the JWT signing secret securely.

### 4️⃣ Configure Task Service

```properties
spring.application.name=task-service

server.port=8083

spring.datasource.url=jdbc:postgresql://localhost:5432/task_management
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

employee.service.url=http://localhost:8082

eureka.client.register-with-eureka=true
eureka.client.fetch-registry=true
eureka.client.service-url.defaultZone=http://localhost:8761/eureka/
eureka.instance.prefer-ip-address=true
```

### 5️⃣ Configure Eureka Server

```properties
spring.application.name=service-registry

server.port=8761

eureka.instance.hostname=localhost

eureka.client.register-with-eureka=false
eureka.client.fetch-registry=false

eureka.client.service-url.defaultZone=http://localhost:8761/eureka/
```

Enable the Eureka Server:

```java
@SpringBootApplication
@EnableEurekaServer
public class ServiceRegistryApplication {

    public static void main(String[] args) {

        SpringApplication.run(
            ServiceRegistryApplication.class, args
        );
    }
}
```

### 6️⃣ Configure API Gateway

```properties
spring.application.name=api-gateway

server.port=8080

# Employee Service Routing

spring.cloud.gateway.server.webflux.routes[0].id=employee-service
spring.cloud.gateway.server.webflux.routes[0].uri=http://localhost:8082
spring.cloud.gateway.server.webflux.routes[0].predicates[0]=Path=/api/auth/**,/api/employees/**,/api/leaves/**,/api/wfh/**,/api/attendance/**,/api/dashboard/**

# Task Service Routing

spring.cloud.gateway.server.webflux.routes[1].id=task-service
spring.cloud.gateway.server.webflux.routes[1].uri=http://localhost:8083
spring.cloud.gateway.server.webflux.routes[1].predicates[0]=Path=/api/tasks/**
```

The property namespace above targets the modern
Spring Cloud Gateway Server WebFlux configuration.

### 7️⃣ Start Backend Services

Run each Spring Boot application in a separate terminal.

```bash
# Eureka Server
cd service-registry
mvn spring-boot:run
```

```bash
# Employee Service
cd employee-service
mvn spring-boot:run
```

```bash
# Task Service
cd task-service
mvn spring-boot:run
```

```bash
# API Gateway
cd api-gateway
mvn spring-boot:run
```

Run these commands from the repository root in
separate terminals.

Configure the required database credentials and
JWT secret before starting the services.

### 8️⃣ Configure Frontend

Create or update the frontend `.env` file:

```env
VITE_API_URL=http://localhost:8080
```

Configure the API client:

```javascript
import { makeClient } from "./attach.js";

export default makeClient(
    import.meta.env.VITE_API_URL ||
    "http://localhost:8080"
);
```

Configure both Employee and Task API clients
to use the same Gateway URL.

Ensure CORS is configured to allow requests
from the frontend origin.

### 9️⃣ Start Frontend

```bash
cd frontend

npm install

npm run dev
```

---

## 🌍 Application URLs

| Application | URL |
|-------------|-----|
| ⚛️ React Frontend | [localhost:5173](http://localhost:5173) |
| 🌐 API Gateway | [localhost:8080](http://localhost:8080) |
| 👤 Employee Service | [localhost:8082](http://localhost:8082) |
| 📋 Task Service | [localhost:8083](http://localhost:8083) |
| 🔍 Eureka Dashboard | [localhost:8761](http://localhost:8761) |
| 🗄️ PostgreSQL | localhost:5432 |

---

## 🧪 API Testing

REST APIs can be tested using Postman.

### Recommended Testing Workflow

- [ ] Start PostgreSQL.
- [ ] Start Eureka Server.
- [ ] Start Employee Service.
- [ ] Start Task Service.
- [ ] Verify service registration in Eureka.
- [ ] Start API Gateway.
- [ ] Create an employee using an authorized request.
- [ ] Register the existing employee.
- [ ] Login and obtain JWT token.
- [ ] Test protected Employee Service APIs.
- [ ] Create a task for an existing employee.
- [ ] Update task status.
- [ ] Test leave and WFH requests.
- [ ] Verify dashboard information.
- [ ] Test frontend integration.

### Test Gateway Routing

```http
GET http://localhost:8080/api/employees
```

```http
GET http://localhost:8080/api/tasks
```

### Verify Eureka Registration

```http
GET http://localhost:8761/eureka/apps
```

Add the following header to retrieve JSON:

```http
Accept: application/json
```

---

## 🎯 Software Engineering Concepts

This project demonstrates practical implementation of:

| Concept | Implementation |
|---------|----------------|
| Microservices Architecture | Independent business services |
| REST Architecture | HTTP-based API communication |
| Layered Architecture | Controller, Service and Repository layers |
| Dependency Injection | Spring-managed components |
| ORM | Spring Data JPA and Hibernate |
| Authentication | Spring Security and JWT |
| Password Security | BCrypt password encoding |
| Service Registry | Netflix Eureka |
| API Gateway Pattern | Centralized request routing |
| Database-per-Service | Independent PostgreSQL databases |
| Inter-Service Communication | Spring RestClient |
| Configuration Management | External application properties |
| Frontend Integration | React and Axios |

---

## 📈 Project Roadmap

### Core Development

- [x] Employee management.
- [x] Employee registration and login.
- [x] JWT authentication in Employee Service.
- [x] Leave management.
- [x] Work-from-home management.
- [x] Attendance retrieval.
- [x] Employee dashboard.
- [x] Task Management microservice.
- [x] Independent PostgreSQL databases.
- [x] RestClient communication.
- [x] JWT token propagation.
- [x] Eureka Server setup.

### Integration & Verification

- [ ] Complete service registration verification.
- [ ] Complete API Gateway integration testing.
- [ ] Complete centralized frontend integration.
- [ ] Complete end-to-end API testing.

---

## 🚀 Future Enhancements

- [ ] Independent JWT security for Task Service.
- [ ] Role-based access control.
- [ ] Centralized authentication and authorization.
- [ ] Global exception handling improvements.
- [ ] Dynamic routing using Eureka.
- [ ] Spring Cloud LoadBalancer.
- [ ] Resilience4j Circuit Breaker.
- [ ] Spring Cloud Config Server.
- [ ] Redis caching.
- [ ] Apache Kafka event-driven communication.
- [ ] Email notifications.
- [ ] Automated attendance check-in and check-out.
- [ ] Swagger / OpenAPI documentation.
- [ ] Unit and integration testing.
- [ ] Docker containerization.
- [ ] Kubernetes deployment.
- [ ] CI/CD using GitHub Actions.
- [ ] Cloud deployment.
- [ ] Prometheus and Grafana monitoring.

---

## 📸 Application Screenshots

Screenshots can be added after frontend integration.

| Login | Employee Dashboard |
|-------|--------------------|
| Add login screenshot | Add dashboard screenshot |

| Task Management | Eureka Dashboard |
|-----------------|------------------|
| Add task screenshot | Add Eureka screenshot |

---

## 🤝 Contributing

Contributions, suggestions and improvements are welcome.

1. Fork the repository.
2. Create a feature branch.
3. Implement your changes.
4. Commit your changes.
5. Push the branch.
6. Open a pull request.

```bash
git checkout -b feature/new-feature

git add .

git commit -m "Add new feature"

git push origin feature/new-feature
```

---

## 👨‍💻 Author

<div align="center">

### Adarsh Khot

**Java Backend Developer | Spring Boot | Microservices**

Passionate about building scalable backend systems,
REST APIs and full-stack applications.

[![GitHub](https://img.shields.io/badge/GitHub-Adarsh4220-181717?style=for-the-badge&logo=github)](https://github.com/Adarsh4220)

</div>

---

<div align="center">

### ⭐ Support This Project

If you find this project useful, consider giving
the repository a star!

![Java](https://img.shields.io/badge/Built_With-Java-orange?style=flat-square)
![Spring](https://img.shields.io/badge/Powered_By-Spring_Boot-green?style=flat-square)
![Architecture](https://img.shields.io/badge/Designed_With-Microservices-blue?style=flat-square)

**Built with ❤️ by Adarsh Khot**

</div>
