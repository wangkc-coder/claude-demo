# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build & Run

```bash
# Build and run
mvn spring-boot:run

# Build only
mvn clean package

# Run tests
mvn test
```

The application starts on port **8082**. H2 console is available at [http://localhost:8082/h2-console](http://localhost:8082/h2-console) (JDBC URL: `jdbc:h2:mem:testdb`, user: `sa`, no password).

## Project Overview

Spring Boot 2.7.18 + Java 8 + Maven project with MyBatis and H2 in-memory database. Demonstrates a standard CRUD REST API for a `User` entity.

## Architecture

Standard three-layer architecture:

```
controller → service → mapper (MyBatis) → DB
```

- **controller/** — `@RestController` classes. `UserController` exposes `/users` endpoints; `HelloController` is a health-check at `/hello`.
- **service/** — `@Service` with business logic. `UserService` sits between controller and mapper.
- **mapper/** — MyBatis `@Mapper` interfaces. XML SQL definitions live in `resources/mapper/` (e.g., `UserMapper.xml`).
- **entity/** — Plain POJOs mapped to database tables.

MyBatis is configured with `map-underscore-to-camel-case: true`, so `t_user` column names map to `camelCase` Java fields automatically.

## Database

H2 in-memory database, initialized via `resources/schema.sql` on every startup (`spring.sql.init.mode=always`). The table `t_user` is pre-populated with two rows. Switch to MySQL by changing the datasource in `application.yml` (the MySQL driver is already on the classpath).

## API Endpoints

| Method | Path         | Description          |
|--------|--------------|----------------------|
| GET    | `/hello`     | Health check         |
| GET    | `/users`     | List all users       |
| GET    | `/users/{id}`| Get user by ID       |
| POST   | `/users`     | Create user (params: `name`, `email`) |
