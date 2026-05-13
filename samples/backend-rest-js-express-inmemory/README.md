# Specmatic Order API — Express

A sample Backend REST API demonstrating [Specmatic](https://specmatic.io/) contract testing with Node.js/Express.

## Prerequisites

- Node.js 20+
- Java Runtime 17+ (required by Specmatic)

## Run Locally

```bash
npm install
npm test
```

This runs Specmatic contract tests against the Express app. Specmatic auto-generates tests from the OpenAPI spec — no manual test code needed.

## Run the Server

```bash
npm start
```

Server starts on `http://localhost:8080`.

## How It Works

1. `specmatic.yaml` points to the [central contract repo](https://github.com/specmatic/specmatic-order-contracts)
2. Specmatic pulls the OpenAPI spec (`api_order_v3.yaml`)
3. Generates test requests from the spec's examples
4. Fires them at the running Express app
5. Validates responses match the schema

## API Endpoints

- `GET/POST /products` — list/create products
- `GET/POST/DELETE /products/:id` — get/update/delete product
- `PUT /products/:id/image` — upload product image
- `GET/POST /orders` — list/create orders
- `GET/POST/DELETE /orders/:id` — get/update/delete order

## Docker

```bash
docker build -t specmatic-order-api-express .
docker run -p 8080:8080 specmatic-order-api-express
```
