# Spring Boot Training Project - Backend API

This project is a sample backend API built with Spring Boot, designed for training purposes. It provides a simple CRUD interface for managing Products.

## 🚀 Getting Started

### Prerequisites

- Java 21 or higher
- Maven 3.6+

### Running the Application

```bash
./mvnw spring-boot:run
```

The server will start on `http://localhost:8080`.

---

## 🗄️ 1. How to access H2 Database (In-Memory)

Since this project uses an in-memory database, you can view the data directly in your browser while the application is running.

1. **Open Browser**: Go to `http://localhost:8080/h2-console`
2. **Login Settings**:
    - **JDBC URL**: `jdbc:h2:mem:training-db`
    - **User Name**: `sa`
    - **Password**: (leave empty)
3. **Connect**: Click **Connect** or **Test Connection**.

---

## 📡 2. How to call the APIs

You can use tools like **Postman**, **Insomnia**, or **cURL** to interact with the API.

### Base URL: `http://localhost:8080/api/products`

| Method | Endpoint | Description | Request Body (JSON) |
| :--- | :--- | :--- | :--- |
| **GET** | `/` | Get all products | N/A |
| **GET** | `/{id}` | Get product by ID | N/A |
| **POST** | `/` | Create a new product | `{"name": "String", "price": Number}` |
| **DELETE** | `/{id}` | Delete a product | N/A |

#### Example POST Request

```bash
curl -X POST http://localhost:8080/api/products \
     -H "Content-Type: application/json" \
     -d '{"name": "IPhone 15", "price": 999}'
```

---

## 🏗️ 3. Code Structure and Workflow

The project follows a standard N-Tier Architecture, making it easy to maintain and test.

### Folder Structure (`src/main/java/.../backend/`)

- **`controller/`**: Handles incoming HTTP requests and returns responses.
- **`service/`**: Contains business logic. This layer acts as a bridge between Controllers and Repositories.
- **`repository/`**: Interfaces that extend Spring Data JPA to perform database operations (CRUD).
- **`model/`**: Represents the database diningTable (Entity).
- **`dto/`**: (Data Transfer Objects) Used to define what data flows in (requests) and out (responses) of the API.

### Workflow Example: Creating a Product

```mermaid
sequenceDiagram
    participant Client
    participant Controller
    participant Service
    participant Repository
    participant Database

    Client->>Controller: POST /api/products (JSON)
    Controller->>Service: create(ProductCreateRequest)
    Service->>Repository: save(Product)
    Repository->>Database: INSERT INTO products
    Database-->>Repository: Success
    Repository-->>Service: Product (Entity)
    Service-->>Controller: ProductResponse (DTO)
    Controller-->>Client: 200 OK (JSON)
```

1. **Request**: Client sends a POST request with JSON to the `ProductController`.
2. **Validation**: `ProductCreateRequest` (DTO) ensures the data is valid (e.g., name is not blank).
3. **Logic**: `ProductController` calls `ProductService`.
4. **Transformation**: `ProductService` converts the DTO into a `Product` entity.
5. **Storage**: `ProductService` calls `ProductRepository` to save the entity into the H2 database.
6. **Response**: The saved data is converted back to `ProductResponse` (DTO) and sent back to the client.

---

## 🛠️ Tech Stack

- **Spring Boot 4.0.2**: Core framework.
- **Spring Data JPA**: Database abstraction.
- **H2 Database**: Lightweight in-memory database.
- **Lombok**: Reduces boilerplate code (Getters/Setters).
- **Jakarta Validation**: Ensures data integrity.
