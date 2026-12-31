# Architecture

## 1. Overview

Linkly is a small full-stack URL shortening application. It uses a React frontend to communicate with a Spring Boot REST API. The backend persists shortened URL records in MySQL through Spring Data JPA.

## 2. High-level architecture

```mermaid
flowchart LR
    U[User] --> UI[React + Vite frontend]
    UI -->|HTTP / JSON| API[Spring Boot REST API]
    API --> C[ShortUrlController]
    C --> S[ShortUrlService]
    S --> R[ShortUrlRepository]
    R --> DB[(MySQL database)]
    U -->|Open short link| API
    API -->|HTTP 302 redirect| DEST[Original destination]
```

## 3. Backend layers

- **Controller:** `ShortUrlController` exposes the HTTP endpoints and translates requests into service calls.
- **Service:** `ShortUrlService` contains the URL creation, short-code allocation, lookup and click-counting logic.
- **Repository:** `ShortUrlRepository` uses Spring Data JPA to access `ShortUrl` records.
- **Entity:** `ShortUrl` represents a shortened URL in the database.
- **DTOs:** `CreateShortUrlRequest` and `ShortUrlResponse` define the API request and response shapes.
- **Exception handling:** `ApiExceptionHandler` maps selected application errors to HTTP responses.

## 4. URL creation flow

1. The frontend submits the original URL and optional expiry period.
2. The controller validates the request using Bean Validation.
3. The service generates a seven-character short code.
4. The service checks whether the code already exists.
5. The service attempts to save the record.
6. A database uniqueness constraint provides the final protection against duplicate codes.
7. The API returns the created link details.

## 5. Redirect flow

1. A visitor opens `/{code}`.
2. The service looks up the code.
3. If the record does not exist or has expired, the API returns a not-found response.
4. Otherwise, the click count is incremented and the API returns an HTTP 302 redirect to the original URL.

## 6. Technology versions

- Java 17
- Spring Boot 2.7.3
- Maven
- Spring Web
- Spring Data JPA
- MySQL
- React 18.2.0
- Vite 4.4.9

The versions are intentionally retained from the historical project setup. This documentation does not claim that the newly assembled application was developed in 2022.
