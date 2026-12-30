# Parquetry Backend

Backend application for the Parquetry e-commerce platform, built with Java and Spring Boot.

The application will provide a REST API, business logic, data persistence,
authentication, and authorization.

## Technology Stack

- Java 21
- Spring Boot 4.2.0
- Spring Web MVC
- Spring Security
- Spring Data JPA
- Spring Validation
- Spring Boot Actuator
- PostgreSQL 19
- Flyway
- Docker Compose
- Testcontainers
- Maven
- Lombok

## Prerequisites

Make sure the following tools are installed:

- JDK 21
- Docker Desktop with Docker Compose

The Maven Wrapper is included in the project.

## Getting Started

All commands below should be executed from the `parquetry-backend` directory.

### 1. Configure environment variables

Create a `.env` file using the provided `.env.example` template.

**Windows (PowerShell)**

```powershell
Copy-Item .env.example .env
```

**Linux / macOS**

```bash
cp .env.example .env
```

Configure the following environment variables:

| Variable | Description | Required |
|----------|-------------|----------|
| `POSTGRES_DB` | Database name | Yes |
| `POSTGRES_USER` | PostgreSQL username | Yes |
| `POSTGRES_PASSWORD` | PostgreSQL password | Yes |

Set a non-empty password before starting the application.

The `.env` file is excluded from version control.
Never commit actual credentials to the repository.

### 2. Start Docker

Start Docker Desktop and ensure that the Docker Engine is running.

```bash
docker ps
```

### 3. Run the application

**Windows (PowerShell)**

```powershell
.\mvnw.cmd spring-boot:run
```

**Linux / macOS**

```bash
./mvnw spring-boot:run
```

Alternatively, run `ParquetryBackendApplication` from your IDE
with `parquetry-backend` as the working directory.

Spring Boot Docker Compose support automatically starts PostgreSQL
and configures the database connection for local development.

The application is available at `http://localhost:8080`.

## Database

The project uses PostgreSQL 19 managed by Docker Compose.

| Property | Value |
|----------|-------|
| Database | PostgreSQL 19 |
| Host | 127.0.0.1 |
| Port | 5432 |
| Database name | Configured in `.env` |
| Data storage | Docker named volume |
| Schema migrations | Flyway |
| Hibernate DDL mode | validate |

### Database Management

Start PostgreSQL manually:

```bash
docker compose up -d --wait
```

Check the container status:

```bash
docker compose ps
```

View PostgreSQL logs:

```bash
docker compose logs -f postgres
```

Stop PostgreSQL:

```bash
docker compose stop
```

Remove containers while preserving the named database volume:

```bash
docker compose down
```

> **Warning:** Running `docker compose down -v` removes the database
> volume and its stored data.

## Database Migrations

Database schema changes are managed by Flyway.

Migration scripts should be placed in:

```text
src/main/resources/db/migration/
```

Migration naming convention:

```text
V<version>__<description>.sql
```

Example:

```text
V1__create_categories_table.sql
```

Flyway applies pending migrations during application startup.

Hibernate validates the database schema against JPA entity mappings.

## Running Tests

Integration tests use Testcontainers with PostgreSQL 19.

Docker Engine must be running before executing the tests.
The development database does not need to be started manually.

**Windows (PowerShell)**

```powershell
.\mvnw.cmd test
```

**Linux / macOS**

```bash
./mvnw test
```

Testcontainers creates an isolated PostgreSQL container for testing,
independent of the development database.

## Application Health

Spring Boot Actuator provides a health endpoint:

```http
GET /actuator/health
```

Local URL:

http://localhost:8080/actuator/health

Expected response:

```json
{
  "status": "UP"
}
```

## Project Status

- [x] Spring Boot project initialized
- [x] PostgreSQL configured
- [x] Docker Compose configured
- [x] Environment variables configured
- [x] Persistent database storage configured
- [x] Flyway initialized
- [x] Application startup verified
- [x] Testcontainers configured
- [x] Application context integration test passed
- [ ] Database schema designed
- [ ] Initial database migrations created
- [ ] Domain entities implemented
- [ ] REST API implemented
- [ ] Authentication and authorization implemented
