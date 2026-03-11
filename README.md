# Product Catalog

A simple REST API for managing a product catalog.
The application is built with **Spring Boot** and uses **H2 Database** with **Liquibase** for database migrations.

---

# Technologies

* Java 21
* Spring Boot
* Spring Data JPA
* Maven
* H2 Database
* Liquibase

---

# Requirements

Before running the project, make sure you have installed:

* **Java 21 or higher**
* **Git**
* **Maven** (optional – the project includes Maven Wrapper)

You can verify Java installation with:

```bash
java -version
```

---

# Project Setup

1. Clone the repository

```bash
git clone https://github.com/maciej-karolczak/product-catalog.git
```

2. Navigate to the project directory

```bash
cd product-catalog
```

3. Build the project

Linux / macOS:

```bash
./mvnw clean install
```

Windows:

```bash
mvnw.cmd clean install
```

---

# Running the Application

## Option 1 – Using Maven Wrapper

Linux / macOS:

```bash
./mvnw spring-boot:run
```

Windows:

```bash
mvnw.cmd spring-boot:run
```

---

## Option 2 – Run the JAR file

After building the project, run:

```bash
java -jar target/product-catalog-0.0.1-SNAPSHOT.jar
```

---

# Database

The application uses an **H2 in-memory database**.

Configuration example (`application.properties`):

```
spring.datasource.url=jdbc:h2:mem:productdb
spring.datasource.username=sa
spring.datasource.password=
```

Database migrations are executed automatically by **Liquibase** during application startup.

---

# H2 Database Console

You can access the H2 database console in your browser:

```
http://localhost:8080/h2-console
```

Connection details:

```
JDBC URL: jdbc:h2:mem:productdb
User: sa
Password:
```

---

# API

By default, the application runs on:

```
http://localhost:8080
```

Example endpoints:

### Get all products

```
GET /products
```

### Get product by ID

```
GET /products/{id}
```

### Create a new product

```
POST /products
```

Example request body:

```json
{
  "name": "Laptop",
  "producerId": 1,
  "attributes": [
    {
      "name": "RAM",
      "value": "16GB"
    }
  ]
}
```

---

# Project Structure

```
src
 ├── controller
 ├── service
 ├── repository
 ├── model
 ├── dto
 └── config
```

* **controller** – REST API endpoints
* **service** – business logic
* **repository** – database access layer
* **model** – JPA entities
* **dto** – data transfer objects
* **config** – application configuration

---

# Testing the API

After starting the application, you can test the API using:

* Postman
* curl
* IntelliJ HTTP Client

Example request:

```bash
curl http://localhost:8080/products
```
