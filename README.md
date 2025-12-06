# Ola Clone Backend

Ride sharing backend API built with Spring Boot. This was my practice exam project.

## Tech Used

- Java 17
- Spring Boot 4.0.0
- MongoDB for database
- Spring Security + JWT for auth
- Maven for build

## How to Run

1. Need Java 17 and Maven installed
2. Start MongoDB (default port 27017)
3. Clone the repo
4. Run `mvn clean install`
5. Start with `mvn spring-boot:run`

Runs on port 8081 by default.

## Config

Check `application.properties` to change:
- MongoDB connection string
- Server port (default 8081)
- JWT secret key and token expiry time

## API Endpoints

### Authentication

**Register User**
```
POST /api/auth/register
Body: {
  "username": "string",
  "password": "string",
  "role": "ROLE_USER" or "ROLE_DRIVER"
}
```

**Login**
```
POST /api/auth/login
Body: {
  "username": "string",
  "password": "string"
}
Returns: { "token": "jwt_token" }
```

### User Endpoints (requires authentication)

**Create Ride**
```
POST /api/v1/rides
Headers: Authorization: Bearer <token>
Body: {
  "pickupLocation": "string",
  "dropLocation": "string"
}
```

**View My Rides**
```
GET /api/v1/user/rides
Headers: Authorization: Bearer <token>
```

**Complete Ride**
```
POST /api/v1/rides/{rideId}/complete
Headers: Authorization: Bearer <token>
```

### Driver Endpoints (requires DRIVER role)

**View Pending Rides**
```
GET /api/v1/driver/rides/requests
Headers: Authorization: Bearer <token>
```

**Accept Ride**
```
POST /api/v1/driver/rides/{rideId}/accept
Headers: Authorization: Bearer <token>
```

## Ride Status Flow

1. REQUESTED - when user creates a ride
2. ACCEPTED - when driver accepts the ride
3. COMPLETED - when ride is finished

## Important Notes

- Passwords are hashed with BCrypt
- JWT tokens valid for 1 hour
- MongoDB must be running or app won't start
- Add token to Authorization header as "Bearer <token>" for protected routes

## Running Tests

Just do:
```
mvn test
```

## Project Structure

```
src/main/java/com/example/ola_clone/
├── config/          # Security and JWT configuration
├── controller/      # REST controllers
├── dto/            # Data transfer objects
├── exception/      # Custom exceptions
├── model/          # Entity models
├── repository/     # MongoDB repositories
├── service/        # Business logic
└── util/          # Utility classes (JWT)
```

That's pretty much it. Let me know if something doesn't work!

