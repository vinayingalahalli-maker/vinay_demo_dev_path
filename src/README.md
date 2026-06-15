# Vehicle Service - Spring Boot Application

A RESTful API service for managing vehicles, built with Spring Boot 3.2.x and Java 17.

## Prerequisites

- **Java 17** or higher
- **Maven 3.8+** (or use the Maven wrapper if included)

## Technology Stack

- Spring Boot 3.2.5
- Spring Web (REST API)
- Spring Data JPA (Data persistence)
- H2 Database (In-memory storage)
- Jackson (JSON serialization)

## Project Structure

```
src/
├── main/
│   ├── java/com/vehicleservice/
│   │   ├── VehicleServiceApplication.java    # Main application entry point
│   │   ├── controller/
│   │   │   └── VehicleController.java        # REST controller with all endpoints
│   │   ├── exception/
│   │   │   └── GlobalExceptionHandler.java   # Global exception handling
│   │   ├── model/
│   │   │   └── Vehicle.java                  # JPA Entity
│   │   └── repository/
│   │       └── VehicleRepository.java        # Spring Data JPA Repository
│   └── resources/
│       └── application.properties            # Application configuration
└── README.md                                 # This file
```

## Building the Application

From the project root directory (where `pom.xml` is located):

```bash
# Compile and package
mvn clean package

# Skip tests during build
mvn clean package -DskipTests
```

## Running the Application

### Option 1: Using Maven

```bash
mvn spring-boot:run
```

### Option 2: Using the JAR file

```bash
java -jar target/vehicle-service-1.0.0.jar
```

The application will start on **port 4500** by default.

## API Endpoints

| Method | Endpoint          | Description              | Status Codes       |
|--------|-------------------|--------------------------|-------------------|
| GET    | /vehicles         | Get all vehicles         | 200, 500          |
| POST   | /vehicles         | Create a new vehicle     | 201, 400, 409, 500|
| GET    | /vehicles/{id}    | Get a vehicle by ID      | 200, 404, 500     |
| PATCH  | /vehicles/{id}    | Update a vehicle         | 200, 400, 500     |
| DELETE | /vehicles/{id}    | Delete a vehicle         | 204, 500          |

## Example Requests

### Create a Vehicle

```bash
curl -X POST http://localhost:4500/vehicles \
  -H "Content-Type: application/json" \
  -d '{
    "nickName": "My Car",
    "vin": "1HGBH41JXMN109186",
    "make": "Honda",
    "model": "Civic",
    "year": "2023",
    "miles": 15000
  }'
```

### Get All Vehicles

```bash
curl http://localhost:4500/vehicles
```

### Get a Vehicle by ID

```bash
curl http://localhost:4500/vehicles/1
```

### Update a Vehicle

```bash
curl -X PATCH http://localhost:4500/vehicles/1 \
  -H "Content-Type: application/json" \
  -d '{
    "miles": 16000
  }'
```

### Delete a Vehicle

```bash
curl -X DELETE http://localhost:4500/vehicles/1
```

## Configuration

The application uses the following default configuration (see `src/main/resources/application.properties`):

- **Server Port**: 4500
- **Database**: H2 in-memory (data is lost on restart)
- **H2 Console**: Available at http://localhost:4500/h2-console
  - JDBC URL: `jdbc:h2:mem:vehicledb`
  - Username: `sa`
  - Password: (empty)

## SDK Compatibility

This application is fully compatible with the generated Vehicle Service Collection Java SDK located at `postman/sdks/Collections SDKs/Vehicle Service Collection/java/`. The SDK can be used as a client to interact with this server when it's running on `http://localhost:4500`.

## Error Handling

All error responses follow a consistent format:

```json
{
  "message": "error description"
}
```
