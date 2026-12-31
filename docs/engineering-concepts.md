# Engineering Concepts

This document distinguishes concepts already present in the current code from areas planned for further engineering work.

## 1. Implemented in the current version

### Layered design
The application separates HTTP handling, business logic, persistence and entity modelling across controller, service, repository and entity classes.

### Dependency injection
Spring manages the service and repository components and injects dependencies through constructors.

### DTOs
Request and response classes keep the API contract separate from the JPA entity.

### Input validation
Bean Validation annotations validate the create request.

### Centralized exception handling
`@RestControllerAdvice` handles not-found, validation and selected service errors.

### Relational integrity
The short-code column has a database uniqueness constraint. This is important because an application-level existence check cannot prevent simultaneous requests from choosing the same code.

### Transaction management
The service uses Spring's `@Transactional` annotations around create and redirect operations.

### Collision retry
Short-code allocation makes a bounded number of attempts and retries after a database uniqueness collision.

## 2. Planned improvements — not yet implemented

### Idempotency
Add an idempotency key to create requests and persist the request/result association. This would allow safe replay of the same client request without creating multiple links. The current API does not implement idempotency.

### Atomic click counting
Replace read-modify-write click increments with an atomic database update, or introduce a suitable concurrency strategy. The current entity counter can lose increments under concurrent updates.

### Optimistic concurrency
Add a version column if concurrent edits to URL records need conflict detection. It is not currently configured.

### Rate limiting
Limit URL creation and redirect traffic to reduce abuse and protect resources.

### Security and URL policy
Strengthen URL validation and define an allowed destination policy. Consider phishing, malicious redirects and server-side request forgery risks if the application later fetches destination URLs for previews or metadata.

### Observability
Add structured logs, metrics, health checks and tracing.

### Database migrations
Adopt Flyway or Liquibase rather than relying on Hibernate schema auto-update.

### Pagination
Add paginated listing and a direct repository lookup for statistics.

### Automated tests
Expand beyond the current Spring Boot context-load test with service unit tests, controller integration tests, repository tests, validation tests and concurrency tests.

## 3. Resilience considerations

Retry should be used only for a known retryable condition. The current bounded retry is specifically for short-code uniqueness collisions. It should not be generalized to every database exception.

Timeouts, circuit breakers and fallbacks are not currently needed for the local core flow and are not implemented. They become relevant if the application adds remote dependencies.
