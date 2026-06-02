# Product Service

Spring Boot service for managing products in the Shopopedia platform.

## About Product Service

Product Service manages product catalog data for the Shopopedia platform. It provides a small REST API for creating products, fetching a product by ID, and listing products with simple search and category filters.

The service currently supports:

- creating a product
- fetching a product by id
- listing products
- filtering products by category or keyword
- checking service health through Spring Boot Actuator

## Tech Stack

- Java 21
- Spring Boot 4
- Spring Web
- Spring Data JPA
- Spring Validation
- Oracle Database

## Base URL

The application runs on port `8083`.

```text
http://localhost:8083
```

## API Response Format

All product APIs return a common wrapper:

```json
{
  "timestamp": "2026-06-02T10:30:00",
  "status": 200,
  "message": "Products fetched successfully",
  "data": []
}
```

### Fields

- `timestamp`: time the response was generated
- `status`: HTTP status code
- `message`: human-readable message
- `data`: response payload

## Product Model

### Request body

```json
{
  "name": "iPhone 15",
  "description": "Latest Apple smartphone",
  "price": 79999,
  "category": "Electronics",
  "stock": 10
}
```

### Response body

```json
{
  "id": 1,
  "name": "iPhone 15",
  "description": "Latest Apple smartphone",
  "price": 79999,
  "category": "Electronics",
  "stock": 10
}
```

## API Details

### 1. Create Product

- **Method:** `POST`
- **Path:** `/api/products`
- **Status:** `201 Created`

Creates a new product.

#### Request body

| Field | Type | Required | Validation |
| --- | --- | --- | --- |
| `name` | String | Yes | Must not be blank |
| `description` | String | No | Optional |
| `price` | Number | Yes | Must be at least `1` |
| `category` | String | Yes | Must not be blank |
| `stock` | Integer | Yes | Must be `0` or greater |

#### Example request

```bash
curl -X POST http://localhost:8083/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "iPhone 15",
    "description": "Latest Apple smartphone",
    "price": 79999,
    "category": "Electronics",
    "stock": 10
  }'
```

#### Example response

```json
{
  "timestamp": "2026-06-02T10:30:00",
  "status": 201,
  "message": "Product created successfully",
  "data": {
    "id": 1,
    "name": "iPhone 15",
    "description": "Latest Apple smartphone",
    "price": 79999,
    "category": "Electronics",
    "stock": 10
  }
}
```

### 2. Get Product By Id

- **Method:** `GET`
- **Path:** `/api/products/{id}`
- **Status:** `200 OK`

Fetches a single product by its database id.

#### Path parameters

| Field | Type | Required |
| --- | --- | --- |
| `id` | Long | Yes |

#### Example request

```bash
curl http://localhost:8083/api/products/1
```

#### Example response

```json
{
  "timestamp": "2026-06-02T10:30:00",
  "status": 200,
  "message": "Product fetched successfully",
  "data": {
    "id": 1,
    "name": "iPhone 15",
    "description": "Latest Apple smartphone",
    "price": 79999,
    "category": "Electronics",
    "stock": 10
  }
}
```

### 3. List Products

- **Method:** `GET`
- **Path:** `/api/products`
- **Status:** `200 OK`

Returns all products when called without filters.

#### Query parameters

| Field | Type | Required | Behavior |
| --- | --- | --- | --- |
| `category` | String | No | Filters products by category, case-insensitive |
| `keyword` | String | No | Searches product names containing the keyword, case-insensitive |

#### Filter behavior

- If `category` is provided and not blank, the service filters by category.
- If `category` is not provided, but `keyword` is provided and not blank, the service filters by product name.
- If neither is provided, the service returns all products.
- If both are provided, `category` takes precedence.

#### Example requests

```bash
curl http://localhost:8083/api/products
```

```bash
curl "http://localhost:8083/api/products?category=Electronics"
```

```bash
curl "http://localhost:8083/api/products?keyword=iphone"
```

#### Example response

```json
{
  "timestamp": "2026-06-02T10:30:00",
  "status": 200,
  "message": "Products fetched successfully",
  "data": [
    {
      "id": 1,
      "name": "iPhone 15",
      "description": "Latest Apple smartphone",
      "price": 79999,
      "category": "Electronics",
      "stock": 10
    }
  ]
}
```

## Error Responses

### Validation Error

Returned when request data fails validation.

- **Status:** `400 Bad Request`

```json
{
  "timestamp": "2026-06-02T10:30:00",
  "status": 400,
  "message": "Validation failed",
  "data": {
    "name": "Product name is required",
    "price": "Price must be greater than 0",
    "category": "Category is required",
    "stock": "Stock cannot be negative"
  }
}
```

### Product Not Found

Returned when the requested product id does not exist.

- **Status:** `404 Not Found`

```json
{
  "timestamp": "2026-06-02T10:30:00",
  "status": 404,
  "message": "Product not found with id: 1",
  "data": null
}
```

## Health Endpoint

Spring Boot Actuator exposes health and info endpoints.

- `GET /actuator/health`
- `GET /actuator/info`

## Local Configuration

The default database configuration is defined in `src/main/resources/application.yml`.

- **Port:** `8083`
- **Database:** Oracle
- **JPA DDL mode:** `update`

Update the datasource values in `application.yml` if your local Oracle connection details are different.

## Run The Application

```bash
./gradlew bootRun
```

Or build the jar:

```bash
./gradlew bootJar
```

Then run the generated jar from `build/libs`.
