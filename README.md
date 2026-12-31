# Linkly — URL Shortener

A full-stack URL shortening application built with Java 17, Spring Boot 2.7.3, Maven, MySQL and React.

> This is a newly assembled portfolio project using the historical Java/Spring Boot versions identified in the earlier project files. The version choices are retained for compatibility; this README does not claim the new application was developed in 2022.

## Features
- Create short links from HTTP/HTTPS URLs.
- Optional link expiry.
- Redirect short links to original destinations.
- List created links and view click counts.
- Unique short-code constraint and collision handling.
- Request validation and centralized API exception handling.
- React dashboard with copy-link action.

## Requirements
- Java 17
- Maven 3.6+
- MySQL 8+
- Node.js 18+ and npm

## Run backend
Create a MySQL database (or allow the configured URL to create it), then:
```bash
cd backend
mvn spring-boot:run
```
Defaults: `jdbc:mysql://localhost:3306/url_shortener`, username `root`, blank password. Override with `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD`.

API runs at `http://localhost:8080`.

## Run frontend
```bash
cd frontend
npm install
npm run dev
```
Open the Vite URL shown in the terminal (normally `http://localhost:5173`).

## API
- `POST /api/urls` — create a short URL. JSON: `{"url":"https://example.com/a/long/path","expiresInHours":24}`. `expiresInHours` is optional.
- `GET /api/urls` — list links.
- `GET /api/urls/{code}` — redirect to the original URL.
- `GET /api/urls/{code}/stats` — retrieve link details and click count.

## Engineering topics
Layered service/repository design, DTOs, validation, exception handling, relational modelling, unique constraints, indexing, transactions, collision handling and integration testing.

## Current limitations / next improvements
This starter portfolio implementation uses a simple random short-code generator and synchronous click counter. For a production deployment, consider atomic database-side click increments, robust URL validation/SSRF-safe destination policy, rate limiting, authentication, pagination, configurable public base URL, database migrations, structured logging, observability and more comprehensive concurrency tests.
