# opendoor-backend

Spring Boot backend for the OpenDoor no-broker rental marketplace.

## Prerequisites

- Java 17+ (the project compiles with `--release 17`)
- PostgreSQL running locally

## Local Database

Default config is in `src/main/resources/application.properties`:

- URL: `jdbc:postgresql://localhost:5432/open-door`
- Username: `postgres`
- Password: `postgres`

Create the database (example):

```sql
CREATE DATABASE "open-door";
```

## Run

Build:

```powershell
.\mvnw clean package
```

Run:

```powershell
.\mvnw spring-boot:run
```

Auth endpoints:

- `POST /api/auth/register`
- `POST /api/auth/login`

## JWT Settings

JWT config keys are in `src/main/resources/application.properties`:

- `jwt.secret`
- `jwt.expiration`

