## API Contract & Type Generation

The Java Spring Boot backend is the **single source of truth** for the REST API contract. TypeScript interfaces and the type-safe HTTP client in the frontend are automatically generated from the backend's OpenAPI 3.1 specification.

### How It Works

1. **Backend (`springdoc-openapi`):** Scans `@RestController` endpoints and Java `record` DTOs annotated with Jakarta Bean Validation (`@NotNull`, `@NotBlank`, `@Size`) to expose the OpenAPI schema at `/v3/api-docs`.
2. **Build Export (`springdoc-openapi-maven-plugin`):** During `mvn verify`, Maven temporarily boots the application, exports the specification to `backend/target/openapi.json`, and shuts down cleanly.
3. **Frontend Generation (`openapi-typescript`):** Reads `openapi.json` and outputs strict TypeScript definitions to `frontend/src/api/generated/schema.d.ts`.
4. **Type-Safe Client (`openapi-fetch`):** Wraps the native `fetch` API using the generated `paths` type (`src/api/client.ts`), enforcing compile-time checks on routes, request bodies, and response payloads.

### Regenerating Frontend Types

Whenever a backend controller or DTO changes:

1. Generate the updated OpenAPI specification from the backend:
   ```bash
   cd backend
   ./mvnw verify