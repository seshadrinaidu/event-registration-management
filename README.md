# 🎟️ Event Registration Management REST API

<p align="center">
  <img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=25&pause=1000&color=6366F1&center=true&vCenter=true&width=650&lines=Event+Registration+Management;Organize+Events.+Manage+Registrations.;Built+with+Java+%26+Spring+Boot" alt="Animated project title" />
</p>

<p align="center">
  A RESTful backend application for managing event registrations, retrieving participant records, filtering registrations by category, updating registration details, and removing records.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-Backend-orange?style=for-the-badge&logo=openjdk" />
  <img src="https://img.shields.io/badge/Spring%20Boot-REST%20API-6DB33F?style=for-the-badge&logo=springboot" />
  <img src="https://img.shields.io/badge/HTTP-CRUD-blue?style=for-the-badge" />
</p>

---

## 📌 Project Overview

The **Event Registration Management REST API** is a backend application developed using Java and Spring Boot.

It provides REST endpoints to manage event registration records through standard HTTP operations.

The application currently supports creating registrations, retrieving all registrations, searching by registration ID, filtering by event category, updating registration details, and deleting registrations.

## ✨ Implemented Features

- **Create Registration:** Register participants through a POST request.
- **Retrieve Registrations:** Fetch all registration records.
- **Find by ID:** Retrieve an individual registration.
- **Category Filtering:** Retrieve registrations based on event category.
- **Update Registration:** Modify existing registration details.
- **Delete Registration:** Remove a registration using its ID.

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | REST API development |
| Spring Web | HTTP request handling |

*Additional technologies and dependencies will be documented after verifying the project configuration.*

## 🏗️ API Documentation

**Base URL**

`http://localhost:8431/events`

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/events` | Register a participant |
| GET | `/events` | Get all registrations |
| GET | `/events/getRegistrationById/{id}` | Get registration by ID |
| GET | `/events/getEventsByCategory/{category}` | Filter by category |
| PUT | `/events/updateRegistrationById/{id}` | Update registration |
| DELETE | `/events/deleteRegistrationById/{id}` | Delete registration |

## 🔄 API Request Flow

```mermaid
flowchart TD
    A[API Client / Postman] --> B[EventController]
    B --> C[EventRegistrationService]
    C --> D[Registration Data Layer]
    D --> E[(Database)]
    E --> D
    D --> C
    C --> B
    B --> F[HTTP Response / JSON]
```

## ⚙️ Getting Started

### Prerequisites

- Java Development Kit
- Maven
- IntelliJ IDEA or another Java IDE
- Postman or another REST API client

### Installation

**1. Clone the repository**

```bash
git clone https://github.com/seshadrinaidu/event-registration-management.git
```

**2. Navigate into the project**

```bash
cd event-registration-management
```

**3. Build the application**

```bash
mvn clean install
```

**4. Run the Spring Boot application**

```bash
mvn spring-boot:run
```

**5. Access the API**

```text
http://localhost:8431/events
```

*Configure the database and application properties according to the actual project configuration.*

## 🧪 Testing

The REST endpoints can be tested using Postman.

Test the following operations:

1. Create a new registration.
2. Retrieve all registrations.
3. Retrieve a registration by ID.
4. Filter registrations by category.
5. Update an existing registration.
6. Delete a registration.

## 🚀 Future Enhancements

- Request validation and centralized exception handling.
- Pagination and sorting.
- Event capacity management.
- Participant authentication and authorization.
- API documentation using OpenAPI/Swagger.

*These are potential enhancements, not claims about currently implemented functionality.*

## 👨‍💻 Developer

**Seshadri Naidu**

Java Backend Developer | MCA Graduate

- GitHub: [@seshadrinaidu](https://github.com/seshadrinaidu)
- LinkedIn: [Seshadri Naidu](https://linkedin.com/in/seshadrinaidu/)

---

<p align="center">
  <i>Building practical backend applications and strengthening Java development skills, one project at a time.</i>
</p>
