# Spring Boot Items Microservice

Spring Boot REST API microservice for managing items with full CRUD operations.

## Quick Start

```bash
cd /workspaces/manage-items-ms
mvn clean install
mvn spring-boot:run
```

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/items` | Get all items |
| GET | `/api/items/{id}` | Get item by ID |
| GET | `/api/items/active/list` | Get active items |
| GET | `/api/items/search?name=keyword` | Search items |
| POST | `/api/items` | Create item |
| PUT | `/api/items/{id}` | Update item |
| DELETE | `/api/items/{id}` | Delete item |

Service runs on `http://localhost:8081`
H2 Console: `http://localhost:8081/h2-console`

Swagger UI: `http://localhost:8081/swagger-ui.html`
OpenAPI JSON: `http://localhost:8081/v3/api-docs`

In Codespaces, forward port 8081 and open the forwarded URL with the same paths.
