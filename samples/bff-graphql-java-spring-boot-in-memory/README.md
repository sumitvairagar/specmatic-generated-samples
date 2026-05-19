# BFF GraphQL Java Spring Boot In-Memory Sample

A Specmatic contract-tested GraphQL BFF built with Java 17 and Spring Boot.

## Prerequisites

- Java 17+
- Docker, when running Specmatic Enterprise GraphQL contract tests
- Network access to clone `https://github.com/specmatic/specmatic-order-contracts.git` on the first Specmatic run

GraphQL is marked as a Specmatic Enterprise protocol in this generator's contract configuration. The generated Spring Boot application and local GraphQL resolver tests run with Maven. Full Specmatic GraphQL contract verification requires the Enterprise runtime or equivalent licensed setup.

## Run Tests

```bash
./mvnw test
```

The default test command runs Spring GraphQL tests derived from the executable contract examples.

To enable the Specmatic GraphQL adapter, run with an Enterprise-capable setup:

```bash
SPECMATIC_GRAPHQL_CONTRACT_TESTS=true ./mvnw test
```

In this local generation run, `io.specmatic:junit5-support:2.46.0` parsed `specmatic.yaml` v3 and cloned the contract repository, but the non-Enterprise JUnit adapter reported `No tests found to run` for the GraphQL SDL contract. Keep the explicit environment flag in place unless your environment provides the required Enterprise GraphQL test support.

## Contract

`specmatic.yaml` points to:

```text
https://github.com/specmatic/specmatic-order-contracts.git
io/specmatic/examples/store/graphql/products_bff.graphqls
```

The central contract repository contains an unversioned GraphQL BFF schema rather than a `v3`-suffixed GraphQL schema. It also does not contain a separate GraphQL backend dependency contract, so this sample is generated against the executable BFF schema and examples directly.

## GraphQL Operations

| Operation | Type | Behavior |
|-----------|------|----------|
| `findAvailableProducts(type: ProductType!, pageSize: Int)` | Query | Returns the contract example product list |
| `findOffersForDate(date: Date!)` | Query | Returns the contract example offers |
| `createProduct(newProduct: NewProductInput!)` | Mutation | Returns the created product using the contract example ID |

## Configuration

| Environment Variable | Default | Description |
|---------------------|---------|-------------|
| `SUT_PORT` | `8080` | Spring Boot service port |
| `SUT_BASE_URL` | `http://localhost:8080` | Base URL used by Specmatic tests |
| `GRAPHQL_PATH` | `/graphql` | GraphQL HTTP endpoint path |

## Docker

```bash
docker build -t bff-graphql-java-spring-boot-in-memory .
docker run -p 8080:8080 bff-graphql-java-spring-boot-in-memory
```
