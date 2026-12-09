# InternTrack
[![CI](https://github.com/tyagivansh877-hash/Internship-Tracker/actions/workflows/ci.yml/badge.svg)](https://github.com/tyagivansh877-hash/Internship-Tracker/actions/workflows/ci.yml)

AI-assisted full-stack learning project for managing internship applications. React/TypeScript, Java 21 Spring Boot, PostgreSQL, Flyway, Docker and GitHub Actions.

## Run locally
Install Docker with Compose. Clone this repository and run:
```sh
export DB_PASSWORD="$(openssl rand -hex 24)"
docker compose up --build -d
```
Open http://localhost:8080 after startup. Register with a username and password of at least 12 characters. Keep the database password securely for future restarts. Use fictional data for demos.

## Features
Application CRUD, six-stage Kanban-style board, search, pipeline counts, current positive-stage share, deadline/interview/follow-up planner, resume version labels, CSV export, exact-token skill matching and explainable priority score. Fee requests flag risk but do not prove fraud. Score is skill coverage minus 40 for expired deadlines, or zero for fee requests; missing requirements score zero. Analytics are current snapshots, not historical conversion rates.

## Architecture
Browser -> nginx -> Spring Security -> REST controller -> JPA -> PostgreSQL. Flyway manages schema. BCrypt hashes passwords; authenticated owner filters isolate records. CSRF tokens protect mutations. See [API contract](docs/api.md).

## Testing
CI runs Maven integration tests against PostgreSQL, Vitest logic tests, TypeScript build and Docker Compose startup smoke test. Local backend tests require a disposable PostgreSQL database and DB_PASSWORD. Frontend: npm install, npm test, npm run build.

## Upgrade
Server-managed browser sessions, persistent skill profiles, Recharts pipeline chart, in-app due-task summary, Swagger UI at /swagger-ui/index.html, and Playwright browser workflow tests. See [deployment checklist](docs/deployment.md).

## Limitations
Local loopback deployment only. HTTP Basic remains available for API clients; browser login uses HttpOnly session cookies. Public deployment requires HTTPS, rate limiting, backups and security review. No JWT, Tailwind, Testcontainers, dependency lockfile, live listing ingestion, background notifications, historical stage events or resume file uploads. In-app reminders are calculated when the dashboard renders. Do not claim production deployment or measured performance. Manual demo: register, create an entry, move stages, compare skills, export CSV, sign out and verify another account cannot see the entry.
