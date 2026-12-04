# Library Management API

A RESTful Library Management System built using **Java 21, Spring Boot, Spring Data JPA, and MySQL**.

This project provides APIs to manage books, library members, and book loans. It also implements validation, exception handling, database relationships, sorting, and pagination.

## Features

### Book Management
- Create, retrieve, update, and delete books.
- Search books by title and author.
- Search using case-insensitive queries.
- Filter available books.
- Sort books by different fields.
- Paginate book results.

### Member Management
- Create, retrieve, update, and delete library members.
- Manage member information.

### Loan Management
- Borrow books for registered members.
- Return borrowed books.
- Prevent borrowing books that are unavailable.
- Track borrowing and return dates.
- Retrieve loan information.

### Additional Features
- DTOs for request and response handling.
- Bean Validation for incoming requests.
- Global exception handling.
- Custom exceptions for missing resources and unavailable books.
- JPA entity relationships.
- Custom JPQL queries.
- JOIN and JOIN FETCH queries.
- Sorting and pagination using Spring Data JPA.

## Technologies Used

- **Java 21**
- **Spring Boot**
- **Spring Web**
- **Spring Data JPA**
- **Hibernate**
- **MySQL**
- **Maven**
- **IntelliJ IDEA**
- **Postman**

## Project Structure

```text
src/main/java/com/example/library/
│
├── controller/
│   ├── BookController.java
│   ├── MemberController.java
│   └── LoanController.java
│
├── dto/
│   ├── BookRequest.java
│   ├── BookResponse.java
│   ├── MemberRequest.java
│   ├── MemberResponse.java
│   ├── BorrowRequest.java
│   └── LoanResponse.java
│
├── entity/
│   ├── Book.java
│   ├── Member.java
│   └── Loan.java
│
├── exception/
│   ├── BookNotAvailableException.java
│   ├── GlobalExceptionHandler.java
│   └── ResourceNotFoundException.java
│
├── repository/
│   ├── BookRepository.java
│   ├── MemberRepository.java
│   └── LoanRepository.java
│
├── service/
│   ├── BookService.java
│   ├── MemberService.java
│   └── LoanService.java
│
└── LibraryApplication.java
```

## Database Relationships

The application uses three main entities:

- **Book:** Stores book details and availability.
- **Member:** Stores library member information.
- **Loan:** Connects a book with a member and tracks borrowing and return dates.

A book can have multiple loan records over time, and a member can borrow multiple books.

## API Endpoints

The application runs on:

```text
http://localhost:9090
```

### Books

| Method | Endpoint | Description |
|---|---|---|
| GET | `/books` | Retrieve all books |
| GET | `/books/{id}` | Retrieve a book by ID |
| POST | `/books` | Add a new book |
| PUT | `/books/{id}` | Update a book |
| DELETE | `/books/{id}` | Delete a book |
| GET | `/books/sort?sortBy=title&direction=asc` | Sort books |
| GET | `/books/paginated?page=0&size=2` | Paginate books |
| GET | `/books/paginated-sorted?page=0&size=2&sortBy=title&direction=asc` | Paginate and sort books |

*Additional search endpoints are also implemented.*

### Members

Member endpoints support creating, retrieving, updating, and deleting members.

### Loans

Loan endpoints support borrowing books, returning books, and retrieving loan records.

## Getting Started

### Prerequisites

Make sure you have installed:

- Java 21 or later
- MySQL
- Git

### 1. Clone the repository

```bash
git clone https://github.com/Arunfr08/library-management-api.git
```

### 2. Open the project

Open the cloned project in IntelliJ IDEA.

### 3. Create the database

Open MySQL and execute:

```sql
CREATE DATABASE library_db;
```

### 4. Configure environment variables

The application uses environment variables for database credentials.

Set the following variables in your run configuration:

```text
DB_USERNAME=your_mysql_username
DB_PASSWORD=your_mysql_password
```

The database connection is configured in `application.properties`.

### 5. Run the application

On Windows, open a terminal in the project directory and execute:

```powershell
.\mvnw.cmd spring-boot:run
```

The application will start on port `9090`.

## Testing

The API can be tested using **Postman** by sending HTTP requests to the application's endpoints.

## Future Improvements

- Add automated unit and integration tests.
- Improve API documentation using Swagger/OpenAPI.
- Add authentication and authorization.
- Improve input validation and error responses.
- Add more advanced search and filtering capabilities.

---

**Author:** Arun Saini

**Repository:** [Library Management API](https://github.com/Arunfr08/library-management-api)
