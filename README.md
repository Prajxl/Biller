# Biller – Smart Billing Management System

Biller is a backend-based billing management application developed using Java, Spring Boot, and PostgreSQL. It is designed to help shopkeepers manage shop registration and generate customer bills with automatically generated bill numbers.

The project is being developed in multiple phases, with the initial focus on building the core billing functionality.

## Tech Stack

- **Language:** Java
- **Framework:** Spring Boot
- **ORM:** Spring Data JPA, Hibernate
- **Database:** PostgreSQL
- **Build Tool:** Maven
- **Security:** Spring Security, JWT
- **API Testing:** Postman
- **Version Control:** Git, GitHub

## Phase 1 – Completed

The first phase focuses on shop registration and core bill generation functionality.

- **Shop Registration:** Register shops with shop name, owner details, email, and a unique shop prefix code.
- **Bill Generation:** Create bills using customer details and product information.
- **Automatic Bill Numbering:** Generate unique bill numbers using the shop prefix, year, and sequential numbering.
- **Bill Calculation:** Calculate subtotal, discount, tax, and final bill amount.
- **Database Integration:** Persist shop and generated bill information in PostgreSQL.
- **REST APIs:** Implement REST endpoints for shop registration and bill generation.

## Phase 2 – Planned

The next phase focuses on extending the billing system with additional functionality.

- **PDF Bill Generation:** Generate downloadable PDF invoices.
- **Email Integration:** Send generated bills to customers through email.
- **Bill Verification:** Allow shopkeepers to retrieve and verify previously generated bills using bill numbers.
- **Enhanced Security:** Improve authentication and authorization for shopkeeper accounts.

## Project Structure

```text
biller/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── ...
│   │   └── resources/
│   └── test/
├── pom.xml
└── README.md
```

## Getting Started

### Prerequisites

- Java 21
- PostgreSQL
- Maven
- Postman

### Setup Instructions

**1. Clone the repository**

```bash
git clone https://github.com/Prajxl/Biller.git
```

**2. Navigate to the project directory**

```bash
cd Biller
```

**3. Configure the database**

Create a PostgreSQL database and configure the connection in `application.properties`.

Use environment variables for database credentials:

```properties
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
```

**4. Run the application**

```bash
mvn spring-boot:run
```

## Author

**Prajwal K.**

- GitHub: [@Prajxl](https://github.com/Prajxl)
- Repository: [Biller](https://github.com/Prajxl/Biller)

---

*Currently developed through Phase 1, with Phase 2 enhancements planned.*
