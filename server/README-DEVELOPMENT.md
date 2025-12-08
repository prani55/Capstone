Development README

1. Start backend (H2 profile):
   - From `server/` run:
     ```powershell
     mvn -Dspring-boot.run.profiles=h2 spring-boot:run
     ```

2. Start frontend (Angular):
   - From `client/` run:
     ```powershell
     npm install
     npm run start:client
     ```

3. Run both together (Windows PowerShell helper):
   - From repo root run: `./start-dev.ps1`

4. Useful commands:
   - Build backend: `mvn -DskipTests package`
   - Build frontend: `npm run build`

Notes:
- Keep `server/uploads/` out of version control (it's in `.gitignore`).
- The project uses an in-memory H2 profile for local dev; production uses MySQL configured in `server/src/main/resources/application.yaml`.
