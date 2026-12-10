# Tornei Calcio ⚽

A web application for managing amateur football tournaments: teams, players, referees, match schedules, results and standings.

Built with **Java 21** and **Spring Boot**, backed by **PostgreSQL**, containerized with **Docker** and deployed on **Azure Container Apps**.

## Features

- **Tournaments**: list of tournaments with participating teams, match calendar and automatically computed standings
- **Teams and players**: team pages with roster and player roles (goalkeeper, defender, midfielder, forward)
- **Matches and referees**: scheduled and played matches, with results and assigned referee
- **Comments**: registered users can comment on matches
- **Authentication and roles**: registration and login with Spring Security; public pages are read-only, while an **admin area** (`/admin/**`) lets administrators create and edit tournaments, teams, players, referees and matches

## Tech stack

| Layer | Technology |
| --- | --- |
| Backend | Java 21, Spring Boot 3 (Web, Data JPA, Validation, Security) |
| Frontend | Thymeleaf server-side templates |
| Database | PostgreSQL (hosted on Neon in production) |
| Deployment | Docker multi-stage build, Azure Container Apps |

## Architecture

Classic layered MVC structure under `src/main/java/it/uniroma3/tornei_calcio/`:

- `model/` — JPA entities (`Torneo`, `Squadra`, `Giocatore`, `Partita`, `Arbitro`, `Commento`, `Utente`, `Credenziali`)
- `repository/` — Spring Data JPA repositories
- `service/` — business logic (e.g. standings computation)
- `controller/` — web controllers, including a separate `AdminController`
- `authentication/` — Spring Security configuration

The repository also includes a short experimental analysis of the **Hibernate N+1 query problem** and of different fetching strategies: see [`src/main/resources/problemaN+1.md`](src/main/resources/problemaN+1.md) (in Italian).

## Run locally

Requirements: Java 21 and a running PostgreSQL instance.

```bash
# create the database
createdb tornei_calcio

# point the app to your database (defaults are in application.properties)
export SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/tornei_calcio
export SPRING_DATASOURCE_USERNAME=<your-user>
export SPRING_DATASOURCE_PASSWORD=<your-password>

./mvnw spring-boot:run
```

The app starts on http://localhost:8080. Sample data is loaded from `src/main/resources/data.sql` at startup.

## Run with Docker

```bash
docker build -t tornei-calcio .
docker run -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=... \
  -e SPRING_DATASOURCE_USERNAME=... \
  -e SPRING_DATASOURCE_PASSWORD=... \
  tornei-calcio
```

## Author

Luigi Romano — Computer Engineering, Roma Tre University
