# Database Design

## 1. Overview

The current implementation uses one main table named `short_urls`.

## 2. Table: `short_urls`

| Column | Type / mapping | Rules | Description |
|---|---|---|---|
| `id` | BIGINT | Primary key, generated identity | Internal record identifier |
| `original_url` | VARCHAR(2048) | NOT NULL | Destination URL |
| `short_code` | VARCHAR(12) | NOT NULL, UNIQUE | Public short identifier |
| `created_at` | DATETIME | NOT NULL | Record creation time |
| `expires_at` | DATETIME | Nullable | Optional expiration time |
| `click_count` | BIGINT | NOT NULL, default 0 | Number of successful redirects |

The entity also declares an index on `short_code`. Since the column is unique, the database may use the unique index created for that constraint; confirm the actual generated schema for the selected MySQL version.

## 3. Relationship diagram

```mermaid
erDiagram
    SHORT_URLS {
        BIGINT id PK
        VARCHAR original_url
        VARCHAR short_code UK
        DATETIME created_at
        DATETIME expires_at
        BIGINT click_count
    }
```

There are no separate click-event or user tables in the current implementation.

## 4. Integrity rules

- Every record must have an original URL.
- Every record must have a short code.
- Short codes must be unique.
- Creation time is required.
- Expiration time is optional.
- Click count starts at zero.

## 5. Concurrency note

The service checks whether a generated code exists before attempting to insert it. That check alone is not concurrency-safe: two requests can observe the same code as available. The database unique constraint is the authoritative protection. The service catches a `DataIntegrityViolationException` and retries code allocation.

The current click counter is incremented on a loaded entity within a transaction. Concurrent redirects can result in lost updates because the implementation does not currently use an atomic database increment or optimistic locking. This is a known improvement area.

## 6. Schema management

The current `application.properties` uses:

```properties
spring.jpa.hibernate.ddl-auto=update
```

This is convenient for local development. A production-oriented version should use a migration tool such as Flyway or Liquibase and should avoid relying on automatic schema updates.
