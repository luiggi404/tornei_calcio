# Tornei Calcio ⚽

A web application for managing football tournaments: teams, players, referees, match schedules, results, automatically computed standings and user comments.

Built with **Java 21** and **Spring Boot**, backed by **PostgreSQL**, containerized with **Docker** and deployed on **Azure Container Apps**. Developed for the *Sistemi Informativi su Web* course at Roma Tre University.

## Features

**Anonymous visitors**
- Browse tournaments and their participating teams
- View each tournament's **calendar** and **standings** (3 points for a win, 1 for a draw)
- Browse teams, rosters (goalkeeper, defender, midfielder, forward), matches and comments

**Registered users** (`DEFAULT` role)
- Sign up and log in
- Write and edit their own comments on matches

**Administrators** (`ADMIN` role, `/admin/**`)
- Create, edit and delete tournaments, teams, players and referees
- Schedule, edit and delete matches
- Enter a match **result** (`SCHEDULED` → `PLAYED`), which updates the standings

## Tech stack

| Layer | Technology |
| --- | --- |
| Backend | Java 21, Spring Boot 3.5 (Web, Data JPA, Validation, Security) |
| Frontend | Thymeleaf templates + `thymeleaf-extras-springsecurity6` |
| Database | PostgreSQL (hosted on **Neon** in production) |
| Build | Maven (wrapper included) |
| Deployment | Docker multi-stage build, image on Docker Hub, **Azure Container Apps** |

## Domain model

```
Torneo  ⟷  Squadra          (@ManyToMany)
Torneo  ─<  Partita         (@OneToMany)
Squadra ─<  Giocatore       (@OneToMany)
Partita >─  Squadra         (homeTeam / awayTeam)
Partita >─  Arbitro
Partita ─<  Commento  >─ Utente
Utente  ─── Credenziali     (@OneToOne: username, BCrypt password, role)
```

Standings are not stored: they are computed from played matches (`RigaClassifica`, `ClassificaDTO`).

## Project structure

```
src/main/java/it/uniroma3/tornei_calcio/
├── authentication/   # Spring Security config (form login, roles)
├── controller/       # MVC controllers (public pages + AdminController)
├── model/            # JPA entities, enums (Ruolo, Stato), standings DTOs
├── repository/       # Spring Data JPA repositories
└── service/          # Business logic
src/main/resources/
├── templates/        # Thymeleaf pages (public, admin, authentication)
├── static/css/       # Stylesheets
├── data.sql          # Sample data loaded at startup
└── problemaN+1.md    # N+1 query problem analysis (in Italian)
```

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

The app starts on http://localhost:8080.

> ⚠️ `data.sql` runs on **every startup** (`spring.sql.init.mode=always`) and begins with `TRUNCATE ... CASCADE`, so any data entered manually is replaced by the sample data on restart.

**Demo account:** `user` / `password` (role `DEFAULT`). An `admin` account (role `ADMIN`) is also created by `data.sql`.

## Run with Docker

```bash
docker build -t tornei-calcio .
docker run -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://<host>:5432/tornei_calcio \
  -e SPRING_DATASOURCE_USERNAME=<user> \
  -e SPRING_DATASOURCE_PASSWORD=<password> \
  tornei-calcio
```

A prebuilt image is available on Docker Hub: `luiss02/tornei-calcio:latest`.

## Deployment

- **Database:** serverless PostgreSQL on [Neon](https://neon.tech)
- **App:** Azure Container Apps (Sweden Central), pulling the Docker Hub image, with the `SPRING_DATASOURCE_*` variables set as secrets

## Performance: the N+1 query problem

[`problemaN+1.md`](src/main/resources/problemaN+1.md) contains a small experimental comparison of fetching strategies for loading tournaments with their teams:

| Strategy | Queries |
| --- | --- |
| LAZY | 1 + N |
| EAGER | 1 + N |
| **JOIN FETCH** | **1** |

The adopted solution is a dedicated JPQL query in `TorneoRepository`:

```java
@Query("SELECT DISTINCT t FROM Torneo t LEFT JOIN FETCH t.squadre")
```

## Author

**Luigi Romano** — Computer Engineering, Roma Tre University — [@luiggi404](https://github.com/luiggi404)
