# Backend - Inventory Challenge with H2 and JPA

## Stack

- Java 17+
- Spring Boot 3.5.x
- Spring Web
- Spring Validation
- Spring Data JPA
- H2 Database
- Maven

## Run

```bash
mvn spring-boot:run
```

The backend runs on port `8080`.

## H2 console

```text
http://localhost:8080/h2-console
```

Connection values:

```text
JDBC URL: jdbc:h2:mem:inventorydb
User: sa
Password:
```

## API

### Products

```http
GET http://localhost:8080/api/products
GET http://localhost:8080/api/products?search=coffee
```

### Orders

```http
POST http://localhost:8080/api/orders
Content-Type: application/json

{
  "items": [
    { "productId": 1, "quantity": 2 }
  ]
}
```

```http
GET http://localhost:8080/api/orders
```

## Test

```bash
mvn test
```
