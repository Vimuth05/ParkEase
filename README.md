# ParkEase – Parking Management System

## 1. Project Overview

ParkEase is a Spring Boot REST API application developed to manage car parks, parking spaces, vehicles, and parking sessions.

The system allows users to manage parking facilities, monitor parking availability, start and end parking sessions, and calculate parking charges. It also supports permit holders who are eligible for free parking.

## 2. Technologies Used

- Java 25
- Spring Boot 4.2.0
- Maven Wrapper
- Spring Web MVC
- Jakarta Bean Validation
- Springdoc OpenAPI / Swagger UI
- JUnit 5
- Mockito
- Git and GitHub
- IntelliJ IDEA

## 3. Main Features

### Car Park Management
- Create, retrieve, update, and delete car parks.
- View all parking spaces belonging to a specific car park.

### Vehicle Management
- Create, retrieve, update, and delete vehicle records.
- Search vehicles by registration number, vehicle type, or owner name.

### Parking Space Management
- Manage different types of parking spaces.
- Support standard, accessible, and EV charging spaces.
- Use inheritance and polymorphism for parking cost calculations.

### Parking Session Management
- Start and end parking sessions.
- Calculate parking charges based on parking duration.
- Prevent an occupied space from being assigned to another active session.
- Prevent a vehicle from having multiple active parking sessions.
- Release parking spaces when sessions are completed.

### Parking Charge Strategy

The application uses the Strategy Design Pattern to support different parking charge policies.

- **Variant A:** Tiered parking charges.
- **Variant B:** Permit holders receive free parking.

The selected strategy is configured through `application.properties`. Variant B is the currently selected configuration.

### Parking Availability Report – Personal Extension

The Parking Availability Report provides an overview of parking availability across registered car parks.

It includes:
- Car park ID, name, and location.
- Total number of parking spaces.
- Number of available spaces.
- Number of occupied spaces.
- Parking availability percentage.

The report calculates availability using the actual parking space records associated with each car park.

**Endpoint:** `GET /api/parking-reports/availability`

## 4. REST API Endpoints

| Resource | Method | Endpoint | Description |
|---|---|---|---|
| Health | GET | `/api/health` | Check application status |
| Car Parks | POST | `/api/car-parks` | Create a car park |
| Car Parks | GET | `/api/car-parks` | Retrieve all car parks |
| Car Parks | GET | `/api/car-parks/{id}` | Retrieve a car park |
| Car Parks | PUT | `/api/car-parks/{id}` | Update a car park |
| Car Parks | DELETE | `/api/car-parks/{id}` | Delete a car park |
| Car Parks | GET | `/api/car-parks/{id}/spaces` | Retrieve spaces in a car park |
| Vehicles | POST | `/api/vehicles` | Create a vehicle |
| Vehicles | GET | `/api/vehicles` | Retrieve all vehicles |
| Vehicles | GET | `/api/vehicles/{id}` | Retrieve a vehicle |
| Vehicles | PUT | `/api/vehicles/{id}` | Update a vehicle |
| Vehicles | DELETE | `/api/vehicles/{id}` | Delete a vehicle |
| Vehicles | GET | `/api/vehicles/search?keyword={keyword}` | Search vehicles |
| Spaces | POST | `/api/spaces` | Create a parking space |
| Spaces | GET | `/api/spaces` | Retrieve all spaces |
| Spaces | GET | `/api/spaces/{id}` | Retrieve a parking space |
| Spaces | PUT | `/api/spaces/{id}` | Update a parking space |
| Spaces | DELETE | `/api/spaces/{id}` | Delete a parking space |
| Parking Sessions | POST | `/api/parking-sessions/start` | Start a session |
| Parking Sessions | GET | `/api/parking-sessions` | Retrieve all sessions |
| Parking Sessions | GET | `/api/parking-sessions/{id}` | Retrieve a session |
| Parking Sessions | PUT | `/api/parking-sessions/{id}/end` | End a session |
| Parking Sessions | GET | `/api/parking-sessions/summary` | Retrieve parking summary |
| Parking Reports | GET | `/api/parking-reports/availability` | Generate availability reports |

## 5. Application Architecture

The application follows a layered architecture:

- **Model:** Contains the domain entities.
- **Controller:** Exposes REST API endpoints.
- **Service:** Implements business logic.
- **Repository:** Manages in-memory data storage.
- **Exception:** Contains custom exceptions and global error handling.
- **Strategy:** Implements interchangeable parking charge policies.
- **Config:** Configures the application and selects the active strategy.

The application uses constructor-based dependency injection.

The repository layer uses a generic `CrudStore<K, T>` interface, implemented by individual in-memory repositories using Java Map collections.

## 6. Domain Model and Inheritance

The four main domain entities are:

- `CarPark`
- `Space`
- `Vehicle`
- `ParkingSession`

The `Space` class is an abstract class with three subclasses:

- `StandardSpace`
- `AccessibleSpace`
- `EvChargingSpace`

Each subclass overrides the `calculateCost()` method to demonstrate inheritance and polymorphism.

## 7. Sample Data and Storage

The application automatically loads sample records at startup using a `CommandLineRunner` implementation.

The initial sample dataset includes:

- 5 car parks
- 5 vehicles
- 5 parking spaces
- 5 parking sessions

The application uses in-memory Map-based repositories. Data is therefore reinitialised when the application restarts.

## 8. Running the Application

### Prerequisites

- Java 17 or later
- Git
- Maven Wrapper included in the project

### Run the application

On Windows PowerShell, execute:

```powershell
.\mvnw.cmd spring-boot:run
```

### Run automated tests

```powershell
.\mvnw.cmd test
```

### Access Swagger UI

After starting the application, open:

http://localhost:8080/swagger-ui/index.html

Swagger UI allows the REST API endpoints to be explored and tested.

## 9. Testing

The project includes automated tests using JUnit 5, Mockito, and Spring MVC testing.

The tests cover:

- Vehicle service operations and searching.
- Parking session creation, validation, and charge calculation.
- Parking session business rules.
- Parking availability calculations.
- Reports for car parks without parking spaces.
- REST API responses for the availability report.

The project has achieved 17 passing automated tests in the latest recorded test run.

The application has also been manually tested through Swagger UI to verify CRUD operations, search functionality, parking summaries, and error responses.

## 10. Personal Extension

The Parking Availability Report was developed as a personal extension to the core parking management functionality.

It provides a consolidated view of available and occupied spaces for each car park, helping users understand parking capacity without manually retrieving and calculating individual space records.

**Extension endpoint:** `GET /api/parking-reports/availability`

## 11. Repository

GitHub Repository:

https://github.com/Vimuth05/ParkEase