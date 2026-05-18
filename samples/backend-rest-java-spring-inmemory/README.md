# Backend REST Java Spring Boot In-Memory Sample

A Specmatic contract-tested Backend REST API built with Java 17 and Spring Boot, using an in-memory data store.

## Prerequisites

- Java 17+
- Maven (wrapper included)

## Run Tests

```bash
./mvnw test
```

On first run, Specmatic clones the contract repository (~50MB). Subsequent runs use the cached contracts in `.specmatic/`.

## How It Works

1. `specmatic.yaml` references the OpenAPI contract from the [specmatic-order-contracts](https://github.com/specmatic/specmatic-order-contracts) repository.
2. `ContractTest.java` implements `SpecmaticContractTest` which starts the Spring Boot app and runs Specmatic contract tests against it.
3. Specmatic sends requests defined by the contract examples and validates responses match the expected schema, status codes, and content types.

## Endpoints

| Method | Path | Description |
|--------|------|-------------|
| GET | /products | List products (optional `type` query param) |
| POST | /products | Create a product |
| GET | /products/{id} | Get product by ID |
| POST | /products/{id} | Update a product |
| DELETE | /products/{id} | Delete a product |
| PUT | /products/{id}/image | Upload product image |
| GET | /orders | List orders (optional `productid`, `status` query params) |
| POST | /orders | Create an order |
| GET | /orders/{id} | Get order by ID |
| POST | /orders/{id} | Update an order |
| DELETE | /orders/{id} | Delete an order |

## Configuration

| Environment Variable | Default | Description |
|---------------------|---------|-------------|
| SUT_PORT | 8080 | Application port |
| SUT_BASE_URL | http://localhost:8080 | Base URL for Specmatic tests |

## Docker

```bash
docker build -t backend-rest-java-spring-inmemory .
docker run -p 8080:8080 backend-rest-java-spring-inmemory
```
