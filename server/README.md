# Issue Tracker - Backend

Run the Spring Boot backend from the `server/` folder.

Requirements:
- Java 21
- Maven

Quick run (development, uses MySQL config in `src/main/resources/application.yaml`):

```powershell
cd server
mvn spring-boot:run
```

Notes:
- The app reads file upload directory from `file.upload-dir` (default `uploads`).
- Swagger UI is available at `/swagger-ui.html` or `/swagger-ui/index.html` when running.
- To use H2 instead of MySQL, replace datasource settings in `application.yaml`.
