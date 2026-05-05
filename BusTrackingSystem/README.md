# 🚍 Bus Tracking System

A Spring Boot REST API with SQLite database, JPA, and a Thymeleaf HTML frontend.

## Tech Stack
- **Maven** – Build & dependency management
- **Spring Boot 3.2** – Application framework
- **Spring Data JPA** – Data access layer (replaces original ArrayList)
- **SQLite** – Persistent file-based database (`busdb.sqlite`)
- **Thymeleaf** – HTML templating for login & dashboard
- **Global Exception Handling** – Custom exceptions with proper HTTP status codes
- **REST API** – JSON endpoints for all operations

## REST API Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| POST | `/api/auth/login` | Admin login (username: admin, password: 1234) |
| POST | `/api/buses` | Add a new bus |
| GET | `/api/buses` | View all buses |
| GET | `/api/buses/{id}/track` | Track a bus by ID |
| DELETE | `/api/buses/{id}` | Delete a bus by ID |

## Running the Application

### Prerequisites
- Java 21+
- Maven 3.6+

### Steps
```bash
# Clone / unzip the project
cd BusTrackingSystem

# Build with Maven
mvn clean package -DskipTests

# Run
java -jar target/BusTrackingSystem-1.0.0.jar
```

Or run directly:
```bash
mvn spring-boot:run
```

Then open: **http://localhost:8080**

Login with: `admin` / `1234`

## Database
The SQLite database file `busdb.sqlite` is created automatically in the working directory on first run. Data **persists across restarts** (unlike the original H2 in-memory setup).

## Exception Handling
| Exception | HTTP Status |
|-----------|-------------|
| `BusNotFoundException` | 404 Not Found |
| `InvalidLoginException` | 401 Unauthorized |
| `DuplicateBusException` | 409 Conflict |
| `@Valid` failures | 400 Bad Request |
| All other errors | 500 Internal Server Error |
