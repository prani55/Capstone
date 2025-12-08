# Issue Tracker - Capstone

This workspace contains a full-stack Issue Tracker MVP.

Folders:
- `server/` - Spring Boot backend (Java 21, Maven)
- `client/` - Angular frontend (placeholder)
- `schema.sql` and `data.sql` - DB schema and optional seed data
- `screenshots/` and `demo-video/` - add deliverables here

Quick start (backend):

```powershell
cd server
mvn spring-boot:run
```

Quick start (frontend):

```powershell
cd client
npm install
ng serve --open
```

-H2 dev profile:

- To run backend against an in-memory H2 DB for quick testing, use the `h2` profile. From `server/` run:

```powershell
mvn -Dspring-boot.run.profiles=h2 spring-boot:run
```

Next steps:
- Fill in Angular components and services in `client/src/app`.
- Adjust DB settings in `server/src/main/resources/application.yaml` to match your MySQL instance or switch to H2 for testing.
