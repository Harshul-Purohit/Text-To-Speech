# Text-to-Speech Backend (Spring Boot)

Spring Boot REST API backend for the Text-to-Speech application.

## Phase 0 Scope
- Maven project configured with Spring Boot `3.5.0` and Java `21` bytecode target.
- Dependencies: `spring-boot-starter-web`, `spring-boot-starter-validation`, `spring-boot-starter-data-mongodb`, `spring-boot-starter-test`.
- Environment-based MongoDB configuration (`MONGODB_URI` via environment variable or `backend/.env`).
- CORS configuration (`CorsConfig.java`) allowing the React frontend (`http://localhost:5173`).
- Basic health check endpoint (`GET /api/health`).

## Running Locally

1. Ensure `JAVA_HOME` points to your JDK installation (e.g., `C:\Program Files\Java\jdk-25`):
   ```powershell
   $env:JAVA_HOME = "C:\Program Files\Java\jdk-25"
   ```
2. Copy `.env.example` to `.env` and add your MongoDB URI:
   ```powershell
   Copy-Item .env.example .env
   ```
3. Run tests and start the server using the Maven Wrapper:
   ```powershell
   .\mvnw.cmd test
   .\mvnw.cmd spring-boot:run
   ```
