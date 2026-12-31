# API Documentation

Base URL for local development: `http://localhost:8080`

## 1. Create a short URL

`POST /api/urls`

### Request

```json
{
  "url": "https://example.com/products/some-long-product-address",
  "expiresInHours": 24
}
```

`expiresInHours` is optional. When omitted or `null`, the link does not expire.

### Success response

HTTP `201 Created`

```json
{
  "originalUrl": "https://example.com/products/some-long-product-address",
  "shortCode": "aB12xYz",
  "shortUrl": "http://localhost:8080/aB12xYz",
  "createdAt": "2026-12-31T10:30:00",
  "expiresAt": "2027-01-01T10:30:00",
  "clickCount": 0
}
```

The short code and timestamps above are illustrative examples.

### Validation

- URL must not be blank.
- URL must start with `http://` or `https://`.
- If supplied, expiry hours must be at least 1.

Invalid requests return HTTP `400 Bad Request` with field validation messages.

## 2. List short URLs

`GET /api/urls`

Returns an array of shortened URL response objects.

## 3. Redirect

`GET /{code}`

For an existing, non-expired code, the API returns HTTP `302 Found` with a `Location` header pointing to the original URL.

If the code does not exist or has expired, the API returns HTTP `404 Not Found`.

## 4. Get link statistics

`GET /api/urls/{code}/stats`

Returns the link details, including its current click count. This endpoint currently searches the list of records in the service layer; a repository method for direct lookup should be added before scaling to larger datasets.

## 5. Error response examples

Not found:

```json
{
  "message": "Short link was not found."
}
```

Expired:

```json
{
  "message": "This short link has expired."
}
```

Validation errors return a JSON object keyed by invalid field name.

## 6. Local CORS

The controller currently permits requests from `http://localhost:5173`, the default Vite development origin. Update this configuration for other frontend origins and production deployment.
