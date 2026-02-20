# Product Management System

A robust, secure RESTful API built with Spring Boot for managing products and their associated items. This project
demonstrates a standard layered architecture (Controller, Service, Repository) and uses JSON Web Tokens (JWT) for
stateless authentication.

## Features

* **CRUD Operations**: Create, Read, Update, and Delete products and items.
* **One-to-Many Mapping**: Manages the relationship between a single Product and multiple Items.
* **JWT Security**: Endpoints are secured using Spring Security and JWT.
* **Pagination & Sorting**: Efficient data retrieval using Spring Data JPA.
* **DTO Pattern**: Uses `ModelMapper` to separate internal database entities from API payloads.
* **Global Exception Handling**: Returns clean, consistent error messages using `@RestControllerAdvice`.

## Tech Stack

* **Java**: 17
* **Framework**: Spring Boot 3.5.11
* **Database**: MySQL
* **ORM**: Spring Data JPA / Hibernate
* **Security**: Spring Security + JWT (jjwt)
* **Utilities**: Lombok, ModelMapper

##  Prerequisites

Before running this application, make sure you have the following installed:

* [Java 17](https://adoptium.net/) or higher
* [Maven](https://maven.apache.org/)
* [MySQL Server](https://dev.mysql.com/downloads/mysql/)
* An API testing tool like [Postman](https://www.postman.com/) or [Insomnia](https://insomnia.rest/)

## Database Configuration

1. Open your MySQL client and create a new database named `pratice`:
   ```sql
   CREATE DATABASE pratice;

IMPORTANT: Update Your Database Credentials!

Before running the app, open src/main/resources/application.properties. You must change the database username and
password to match the ones you use for your local MySQL server.

Properties
spring.datasource.url=jdbc:mysql://localhost:3306/pratice
spring.datasource.username=YOUR_MYSQL_USERNAME   <--- Change this (e.g., root)
spring.datasource.password=YOUR_MYSQL_PASSWORD   <--- Change this
(Note: spring.jpa.hibernate.ddl-auto=update is enabled, so the application will automatically create all the necessary
tables the first time you run it).

Getting Started
Clone the repository (or extract the project files).

Build the project using Maven:

Bash
mvn clean install
Run the application:

Bash
mvn spring-boot:run
The server will start on port 9990. Base URL: http://localhost:9990

 Authentication (How to get access)
This API uses JWT for security. You must first log in to receive a token, and then pass that token in the header of all
subsequent requests.

For testing purposes, an in-memory user is already configured:

Username (Email field): arjun9990

Password: arjun

1. Login to get JWT Token
   Endpoint: POST /auth/login

Description: Authenticates the user and returns a JWT token.

Payload:

JSON
{
"email": "arjun9990",
"password": "arjun"
}
Response:

JSON
{
"jwtToken": "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJhcmp1... (truncated)",
"username": "arjun9990"
}

2. How to use the Token
   For all the endpoints listed below, you must include the token in the Authorization header of your HTTP request.

Key: Authorization

Value: Bearer <your_jwt_token_here>

API Endpoints

1. Create a New Product
   Endpoint: POST /api/v1/products

Description: Creates a new product along with a list of items.

Payload:

JSON
{
"productName": "Gaming Setup",
"createdBy": "Arjun",
"modifiedBy": "Arjun",
"items": [
{
"itemName": "Mechanical Keyboard",
"quantity": 1
},
{
"itemName": "Wireless Mouse",
"quantity": 2
}
]
}

2. Get All Products (with Pagination & Sorting)
   Endpoint: GET /api/v1/products

Description: Retrieves a list of all products. You can customize the response using query parameters.

Query Parameters (Optional):

PageNumber (default: 0)

pageSize (default: 10)

sortBy (default: productId)

sortOrder (default: asc)

Example Request: GET /api/v1/products?PageNumber=0&pageSize=5&sortBy=productName&sortOrder=desc

Response:

JSON
{
"products": [
{
"productId": 1,
"productName": "Gaming Setup",
"createdBy": "Arjun",
"createdOn": "2023-10-27T10:00:00",
"modifiedBy": "Arjun",
"modifiedOn": "2023-10-27T10:00:00",
"items": [
{ "id": 1, "quantity": 1, "itemName": "Mechanical Keyboard", "productId": 1 },
{ "id": 2, "quantity": 2, "itemName": "Wireless Mouse", "productId": 1 }
]
}
],
"pageNumber": 0,
"pageSize": 5,
"totalElements": 1,
"totalPage": 1,
"lastPage": true
}

3. Get Product by ID
   Endpoint: GET /api/v1/products/{id}

Description: Fetches a specific product and its items using its database ID.

Example Request: GET /api/v1/products/1

4. Update an Existing Product
   Endpoint: PUT /api/v1/products/{id}

Description: Overwrites an existing product and its items. (Note: This completely replaces the old items list with the
new one provided).

Payload:

JSON
{
"productName": "Updated Gaming Setup",
"modifiedBy": "System Admin",
"items": [
{
"itemName": "Upgraded Keyboard",
"quantity": 1
}
]
}

5. Get Items for a Specific Product
   Endpoint: GET /api/v1/products/{id}/items

Description: Returns only the list of items belonging to a specific product ID.

Response:

JSON
[
{
"id": 1,
"quantity": 1,
"itemName": "Upgraded Keyboard",
"productId": 1
}
]

6. Delete a Product
   Endpoint: DELETE /api/v1/products/{id}

Description: Deletes a product. Due to CascadeType.ALL, this will also automatically delete all associated items.

Response: "Proudct deleted successfully"

Project Structure Guide for Beginners
Config: Holds static variables and application configuration beans (like ModelMapper).

Controller: The entry points of the API. They receive HTTP requests and return HTTP responses.

DTOs (Data Transfer Objects): Defines the exact JSON structure the API expects and returns, protecting the database
models from being exposed directly.

Exception: Handles custom error throwing (ResourceNotFoundException) and formats global error responses (
GlobalExceptionHandler).

Model (Entities): The Java classes that directly map to MySQL database tables.

Repository: Interfaces that provide out-of-the-box database operations (saving, finding, deleting).

Security: Contains all JWT generation/validation logic, authentication filters, and Spring Security rules.

Service: Holds the core business logic. The controller passes data here to be processed before saving it to the
repository.