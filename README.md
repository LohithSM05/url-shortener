# URL Shortener

A REST API that turns long URLs into short codes and redirects to the original.

## Tech stack
Java 21, Spring Boot 4.2.1, Spring Data JPA, PostgreSQL, Maven

## Endpoints
| Method | Path | Description |
|---|---|---|
| POST | `/shorten` | Send a long URL as plain text; returns a short code |
| GET | `/{code}` | 302 redirect to the long URL, or 404 if not found |

## Run locally (Windows)
1. Create a PostgreSQL database named `urlshortner`.
2. In PowerShell:

```powershell
$env:DB_PASSWORD="your-postgres-password"
.\mvnw.cmd spring-boot:run
```

3. Create a short link:

```powershell
curl.exe -X POST http://localhost:8080/shorten -H "Content-Type: text/plain" -d "https://google.com"
```

4. Open `http://localhost:8080/<code>` in a browser.

5. Input validation


## Planned
link expiry, tests, Redis caching, Docker and deployment
