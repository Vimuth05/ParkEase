# Daily Development Log 

## 13 December 2026

**Work Completed:**
- Created the ParkEase Spring Boot project.
- Configured the initial Maven project structure.
- Set up the project in IntelliJ IDEA.
- Initialised the Git repository.
- Created the initial project structure and pushed it to GitHub.

**Challenges Faced:**
- Configuring the Spring Boot project.
- Understanding the initial Maven project structure.
- Setting up Git and connecting the project to GitHub.

**Outcome:**
- Successfully established the initial ParkEase project.
- Prepared the development environment for implementation.

---

## 15 December 2026

**Work Completed:**
- Created the `ParkingSlot` model class.
- Defined the main parking slot attributes, including slot ID, slot number, vehicle type and availability.
- Implemented constructors, getters and setters.
- Created the `ParkingSlotRepository` and its in-memory implementation.
- Implemented an in-memory storage mechanism using a Java `HashMap`.
- Added repository methods to save, retrieve, find and delete parking slots.

**Challenges Faced:**
- Understanding how to organise model and repository classes within the Spring Boot project.
- Implementing in-memory data storage using Java collections.

**Outcome:**
- Successfully created the ParkingSlot model and repository.
- Established the initial structure for parking slot management.

---

## 18 December 2026

**Work Completed:**
- Created the `ParkingSlotService` class.
- Implemented the service layer to manage parking slot operations.
- Added methods to create and retrieve parking slots.
- Implemented functionality to retrieve all parking slots.
- Added functionality to retrieve a parking slot using its ID.
- Implemented update and delete operations.
- Integrated the service layer with the ParkingSlotRepository.
- Used constructor injection to inject repository dependencies.

**Challenges Faced:**
- Understanding the separation of responsibilities between repository and service layers.
- Handling parking slot retrieval using unique identifiers.
- Implementing service methods while maintaining a layered architecture.

**Outcome:**
- Successfully implemented the ParkingSlotService.
- Established communication between the repository and service layers.
- Completed the core business logic for parking slot management.

---

## 23 December 2026

**Work Completed:**
- Created the `ParkingSlotController` class.
- Implemented REST API endpoints for parking slot management.
- Added POST endpoint to create parking slots.
- Added GET endpoints to retrieve all parking slots and retrieve a specific parking slot by ID.
- Added PUT endpoint to update parking slot details.
- Added DELETE endpoint to remove a parking slot.
- Integrated the controller with the ParkingSlotService.
- Integrated Swagger UI using the Springdoc OpenAPI dependency.
- Configured and tested REST API endpoints through Swagger UI.
- Resolved Maven configuration and execution issues.

**Challenges Faced:**
- Configuring the REST controller and mapping HTTP requests to service methods.
- Resolving Maven execution and dependency-related issues.
- Configuring Swagger UI to document and test API endpoints.

**Outcome:**
- Successfully implemented the ParkingSlot REST API.
- Verified the API endpoints using Swagger UI.
- Confirmed that the Spring Boot application could run successfully.

---

## 24 December 2026

**Work Completed:**
- Added input validation to the ParkingSlot model using Jakarta validation annotations.
- Implemented custom exception handling for missing parking slots.
- Created the `GlobalExceptionHandler` to manage application exceptions.
- Created the `Vehicle` model class.
- Defined vehicle attributes, including vehicle ID, registration number, vehicle type and owner name.
- Added validation annotations to the Vehicle model.
- Created the `VehicleRepository` interface.
- Implemented `InMemoryVehicleRepository` using a HashMap.
- Created the `VehicleService` class.
- Implemented vehicle creation, retrieval, updating and deletion operations.
- Created the `VehicleController` with REST API endpoints.
- Added Swagger operation summaries to the Vehicle API endpoints.
- Created `VehicleNotFoundException`.
- Integrated vehicle-related exception handling into the GlobalExceptionHandler.
- Tested Vehicle CRUD operations through Swagger UI.
- Verified that requesting a nonexistent vehicle ID returned HTTP 404 Not Found.

**Challenges Faced:**
- Implementing validation for incoming API requests.
- Creating custom exceptions and configuring global exception handling.
- Understanding the repository interface and implementation approach.
- Testing different HTTP response codes through Swagger UI.

**Outcome:**
- Successfully implemented Vehicle management functionality.
- Completed Vehicle CRUD operations and exception handling.
- Verified the Vehicle API through Swagger UI.
- Confirmed that missing vehicle records returned an appropriate 404 response.

---

## 26 December 2026

**Work Completed:**
- Created the `CarPark` model class.
- Defined CarPark attributes, including car park ID, name, location and total spaces.
- Added validation annotations to the CarPark model.
- Created the `CarParkRepository` interface.
- Implemented `InMemoryCarParkRepository` using a HashMap.
- Created the `CarParkService` class.
- Implemented methods to create, retrieve, update and delete car parks.
- Added functionality to check whether a car park exists before deletion.
- Created `CarParkNotFoundException`.
- Updated the GlobalExceptionHandler to handle missing car parks.
- Created the `CarParkController`.
- Implemented REST API endpoints for CarPark CRUD operations.
- Added Swagger `@Operation` summaries to the controller endpoints.
- Implemented an endpoint to retrieve parking spaces belonging to a particular car park.

**API Testing Performed:**
- POST – Successfully created a car park.
- GET – Retrieved all car parks.
- GET by ID – Retrieved a specific car park.
- PUT – Successfully updated car park details.
- DELETE – Successfully deleted a car park.
- GET spaces – Retrieved spaces associated with a car park.
- GET by ID – Verified that a nonexistent car park returned HTTP 404 Not Found.

**Challenges Faced:**
- Implementing validation for car park information.
- Connecting the repository, service and controller layers.
- Managing the relationship between car parks and parking spaces.
- Ensuring that missing car park records were handled correctly.

**Outcome:**
- Successfully implemented the CarPark management module.
- Completed and tested CarPark CRUD endpoints.
- Implemented the one-to-many relationship between car parks and parking spaces.
- Verified API responses through Swagger UI.
- Successfully executed Maven tests.

---

## 27 December 2026

**Work Completed:**
- Created the abstract `Space` model class.
- Defined common parking space attributes, including space ID, space number, car park ID and availability.
- Implemented `StandardSpace`, `AccessibleSpace` and `EvChargingSpace` subclasses.
- Applied inheritance and polymorphism to the parking space hierarchy.
- Implemented the `calculateCost()` method in each subclass.
- Configured Jackson polymorphic annotations to support different parking space types.
- Created the `SpaceRepository` interface.
- Implemented `InMemorySpaceRepository` using a HashMap.
- Created the `SpaceService` class using constructor injection.
- Implemented service methods for creating, retrieving, updating and deleting parking spaces.
- Created `SpaceNotFoundException`.
- Updated GlobalExceptionHandler to handle missing parking spaces.
- Created `SpaceController` with CRUD REST API endpoints.
- Added Swagger `@Operation` summaries to the controller endpoints.

**API Testing Performed:**
- POST – Successfully created a Standard parking space.
- POST – Successfully created an Accessible parking space.
- POST – Successfully created an EV Charging parking space.
- GET – Retrieved all parking spaces.
- GET by ID – Successfully retrieved a parking space.
- PUT – Successfully updated parking space details.
- DELETE – Successfully deleted a parking space.
- GET by ID – Verified that a deleted parking space returned HTTP 404 Not Found.
- Executed Maven tests successfully.

**Challenges Faced:**
- Implementing polymorphic JSON deserialization for the abstract Space class.
- Configuring Jackson annotations to identify the correct parking space subclass.
- Implementing separate cost calculation behaviour for each parking space type.
- Adding custom exception handling for missing parking spaces.

**Outcome:**
- Successfully implemented the abstract Space class and its three subclasses.
- Completed the Space repository, service and controller layers.
- Successfully tested the Space CRUD REST API through Swagger UI.
- Verified inheritance and polymorphism in the parking space hierarchy.
- Committed and pushed the Space implementation and related changes to GitHub.

---

## 28 December 2026

**Work Completed:**
- Created the `ParkingSession` model class.
- Defined parking session attributes, including session ID, vehicle ID, space ID, start time, end time, active status, permit holder status and total charge.
- Created the `ParkingSessionRepository` interface.
- Implemented `InMemoryParkingSessionRepository` using a HashMap.
- Created the `ParkingChargeStrategy` interface.
- Implemented `VariantAStrategy` and `VariantBStrategy` to support different parking pricing rules.
- Implemented Variant B to allow permit holders to park free of charge.
- Created `PricingStrategyConfig` to select the pricing strategy based on application properties.
- Configured the selected pricing variant in `application.properties`.
- Created the `ParkingSessionService` class using constructor injection.
- Implemented the start parking session operation.
- Added checks to verify whether the vehicle and parking space exist.
- Implemented a business rule to prevent an occupied parking space from being assigned to another session.
- Implemented a second business rule to prevent a vehicle from having multiple active parking sessions.
- Implemented the end parking session operation.
- Added parking duration calculation and parking charge calculation.
- Implemented functionality to make a parking space available again after ending a session.
- Created the `ParkingSessionController`.
- Implemented REST API endpoints to start, retrieve and end parking sessions.
- Added a parking summary endpoint to provide parking statistics.
- Used Java Streams to calculate parking summary information.
- Added Swagger `@Operation` summaries to the endpoints.
- Updated GlobalExceptionHandler to handle business rule violations using HTTP 409 Conflict.

**API Testing Performed:**
- Created the required Vehicle, CarPark and Space records for testing.
- POST – Successfully started a parking session.
- GET – Retrieved all parking sessions.
- GET by ID – Retrieved a specific parking session.
- PUT – Successfully ended a parking session.
- Verified that an occupied parking space could not be assigned to another session.
- Verified that a vehicle with an active session could not start another session.
- Verified that ending a session restored parking space availability.
- Tested Variant B and confirmed that a permit holder received a parking charge of 0.00.
- Executed Maven tests successfully.

**Automated Testing:**
- Created `ParkingSessionServiceTest` using JUnit and Mockito.
- Tested successful parking session creation.
- Tested rejection of occupied parking spaces.
- Tested prevention of multiple active sessions for the same vehicle.
- Tested parking session completion and charge calculation.
- Tested rejection of an already-ended session.
- Tested handling of a nonexistent parking session.
- Tested parking summary calculations.
- Confirmed that all seven ParkingSession service tests passed.

**Challenges Faced:**
- Implementing the parking session workflow across multiple service classes.
- Enforcing the business rules for occupied parking spaces and active vehicle sessions.
- Calculating parking charges based on parking duration.
- Implementing the Strategy design pattern to support different pricing variants.
- Configuring Spring to select the appropriate pricing strategy through application properties.
- Handling business rule violations using appropriate HTTP response codes.
- Writing unit tests for the parking session business logic.

**Outcome:**
- Successfully implemented the ParkingSession management module.
- Completed the parking session start and end operations.
- Implemented both required parking session business rules.
- Integrated the Variant B free parking rule for permit holders.
- Implemented parking charge calculation using the Strategy design pattern.
- Implemented the parking summary endpoint.
- Verified that parking spaces became available after sessions ended.
- Successfully tested the parking session workflow through Swagger UI.
- Confirmed that all seven ParkingSession service tests passed.
- Maven tests completed successfully.

---

## 29 December 2026

**Work Completed:**
- Introduced a generic `CrudStore<K, T>` repository interface to improve repository reusability.
- Updated the VehicleRepository, CarParkRepository, SpaceRepository and ParkingSessionRepository interfaces to extend the generic CRUD interface.
- Updated the in-memory Space repository implementation to support searching for spaces by car park ID.
- Implemented the Parking Availability Report personal extension.
- Created the `ParkingAvailabilityReport` model class.
- Created `ParkingAvailabilityReportService` to generate parking availability reports for individual car parks and across all car parks.
- Implemented calculations for total spaces, available spaces, occupied spaces and availability percentages.
- Created the `ParkingAvailabilityReportController` and its REST API endpoint.
- Added automated tests for the Parking Availability Report service and controller.
- Improved the GlobalExceptionHandler by adding validation error responses for invalid request data.
- Added Swagger `@Operation` summaries to all ParkingSlotController endpoints.
- Reviewed Swagger operation summary coverage across the REST API controllers.

**Testing Performed:**
- Executed the Maven test suite using `.\mvnw.cmd test`.
- Confirmed that all 17 automated tests passed with no failures or errors.
- Tested invalid vehicle input through Swagger UI.
- Verified that invalid input returned HTTP 400 Bad Request with a meaningful validation message.
- Tested the Parking Availability Report endpoint through Swagger UI.
- Verified that availability reports returned the expected parking space counts and percentages.

**Challenges Faced:**
- Designing a reusable generic repository interface.
- Maintaining compatibility between the generic repository and existing repository implementations.
- Calculating parking availability information accurately.
- Configuring meaningful validation error responses.
- Writing automated tests for the personal extension.
- Ensuring API documentation remained consistent across controllers.

**Outcome:**
- Improved repository design through generic CRUD functionality.
- Implemented the Parking Availability Report personal extension.
- Strengthened input validation and exception handling.
- Completed Swagger operation summaries for the ParkingSlotController.
- Successfully executed all 17 automated tests.
- Committed and pushed the latest Swagger documentation improvements to GitHub.

---

## 30 December 2026

**Work Completed:**
- Reviewed and updated the ParkEase UML class diagram.
- Added the ParkingChargeStrategy interface and its Variant A and Variant B implementations.
- Added PricingStrategyConfig and documented its relationships with the pricing strategies.
- Reviewed the project documentation against the coursework requirements.

**Outcome:**
- Improved the UML diagram to represent the pricing strategy pattern and configuration.
- Updated the project documentation to better reflect the implemented architecture.

---

# Overall Development Progress

During this development period, the following components and features were implemented:

1. ParkingSlot management.
2. Vehicle management.
3. CarPark management.
4. Space management with inheritance and polymorphism.
5. ParkingSession management.
6. Parking charge calculation using the Strategy design pattern.
7. Variant B free parking for permit holders.
8. REST API development using Spring Boot.
9. Swagger UI integration for API documentation and testing.
10. Custom exception handling and input validation.
11. In-memory data storage using Java HashMap collections.
12. Generic repository design using the CrudStore interface.
13. Parking Availability Report personal extension.
14. Automated testing using JUnit and Mockito.
15. Parking summary calculations using Java Streams.

**Development Environment:**
- Java
- Spring Boot
- Maven Wrapper
- IntelliJ IDEA
- Swagger UI / Springdoc OpenAPI
- Git and GitHub
- JUnit and Mockito

**Overall Outcome:**

Successfully developed the main model, repository, service and controller components for the ParkEase parking management application. Implemented the required REST API functionality, object-oriented programming concepts, pricing strategies, business rules and personal extension. Automated tests and Swagger UI were used to verify the application's functionality.