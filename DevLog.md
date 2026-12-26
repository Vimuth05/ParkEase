#  Daily Development Log

## 15 December 2026

**Work Completed:**
- Created the ParkingSlot model class.
- Defined the attributes slotId, slotNumber, vehicleType and available.
- Implemented constructors, getters and setters.
- Created the ParkingSlotRepository class.
- Implemented an in-memory HashMap to store parking slot information.
- Added methods to save, retrieve and delete parking slots.
- Fixed Java syntax errors and successfully executed Maven tests.

**Challenges Faced:**
- Encountered syntax errors in the repository implementation.
- Corrected the Optional.ofNullable() statement.

**Outcome:**
- Successfully implemented and tested the ParkingSlot model and repository.
- Committed and pushed the repository implementation to GitHub.

---

## 18 December 2026

**Work Completed:**
- Created the service package.
- Implemented the ParkingSlotService class.
- Connected the service layer with ParkingSlotRepository using constructor injection.
- Implemented service methods for saving, retrieving and deleting parking slots.
- Executed Maven tests to verify successful compilation.

**Challenges Faced:**
- Ensured the repository dependency was correctly injected into the service class.

**Outcome:**
- Successfully implemented the ParkingSlot service layer.
- Committed and pushed the changes to GitHub.

---

## 23 December 2026

**Work Completed:**
- Created the ParkingSlotController class.
- Implemented REST API endpoints for creating, retrieving and deleting parking slots.
- Configured the controller using Spring REST annotations.
- Integrated Swagger UI using the Springdoc OpenAPI dependency.
- Resolved Maven dependency download and offline-mode issues.
- Successfully accessed the Swagger UI documentation.
- Tested the REST API endpoints through Swagger UI.

**API Testing Performed:**
- POST – Created a parking slot successfully.
- GET – Retrieved all parking slots.
- GET by ID – Retrieved a parking slot using its ID.
- DELETE – Deleted a parking slot.
- Verified the deletion by retrieving all parking slots again.

**Challenges Faced:**
- Initially encountered a 404 error when accessing Swagger UI.
- Resolved Maven offline-mode and dependency resolution issues.
- Successfully configured and accessed Swagger UI.

**Outcome:**
- Successfully implemented and tested the ParkingSlot CRUD REST API.
- Confirmed successful HTTP 200 responses for the tested operations.
- Verified the API behaviour using Swagger UI.

---

## 24 December 2026

**Work Completed:**
- Added Bean Validation annotations to the ParkingSlot model using @NotBlank.
- Configured validation for the slotId, slotNumber and vehicleType fields.
- Enabled request validation in the ParkingSlotController using @Valid.
- Applied validation to both POST and PUT REST API endpoints.
- Tested the validation functionality through Swagger UI.
- Implemented custom exception handling for missing parking slots.
- Created the Vehicle model class with its required attributes.
- Added constructors, getters, setters and validation to the Vehicle model.
- Created the VehicleRepository interface and InMemoryVehicleRepository implementation.
- Implemented the VehicleService using constructor injection.
- Created the VehicleController with CRUD REST API endpoints.
- Implemented VehicleNotFoundException and updated the GlobalExceptionHandler.

**API Testing Performed:**
- Tested creating parking slots with invalid and valid data.
- Verified HTTP 400 responses for invalid parking slot requests.
- Tested Vehicle POST, GET, PUT and DELETE operations through Swagger UI.
- Verified that missing vehicle IDs return HTTP 404 with an appropriate error message.
- Executed Maven tests successfully.

**Challenges Faced:**
- Ensured validation annotations were correctly applied.
- Configured custom exception handling for missing resources.
- Resolved issues encountered during Vehicle deletion and retrieval.
- Ensured that missing vehicle records return HTTP 404 instead of HTTP 500.

**Outcome:**
- Successfully implemented input validation and custom exception handling.
- Completed the Vehicle model, repository, service and controller.
- Successfully tested the Vehicle CRUD operations.
- Committed and pushed the completed Vehicle implementation to GitHub.

---

## 26 December 2026

**Work Completed:**
- Created the CarPark model class.
- Defined the attributes `carParkId`, `name`, `location` and `totalSpaces`.
- Implemented constructors, getters and setters.
- Added Bean Validation using `@NotBlank`, `@NotNull` and `@Min`.
- Created the CarParkRepository interface.
- Implemented InMemoryCarParkRepository using a HashMap.
- Created the CarParkService class with constructor injection.
- Implemented create, retrieve, update and delete service methods.
- Created CarParkNotFoundException.
- Updated GlobalExceptionHandler to handle missing car park records.
- Created CarParkController and implemented all five CRUD REST API endpoints.
- Added Swagger `@Operation` summaries to the endpoints.
- Enabled request validation using `@Valid`.
- Successfully executed Maven tests.

**API Testing Performed:**
- POST – Successfully created a car park (HTTP 201 Created).
- GET – Successfully retrieved all car parks (HTTP 200 OK).
- GET by ID – Successfully retrieved a car park using its ID (HTTP 200 OK).
- PUT – Successfully updated car park details (HTTP 200 OK).
- DELETE – Successfully deleted a car park (HTTP 204 No Content).
- GET by ID – Verified that a deleted or nonexistent car park returns HTTP 404 Not Found.
- Repeated the DELETE test with a fresh record to verify successful deletion.

**Challenges Faced:**
- Initially entered an incorrect Maven command, resulting in an unknown lifecycle phase error.
- Encountered an HTTP 404 response during the first DELETE test because the record was already missing.
- Created a fresh car park record and repeated the deletion test to verify the correct behaviour.

**Outcome:**
- Successfully implemented the CarPark model, repository, service and controller.
- Completed and tested all five CarPark CRUD endpoints through Swagger UI.
- Verified successful HTTP responses for creation, retrieval, updating and deletion.
- Confirmed custom handling of missing car park records.
- CarPark implementation tested successfully and ready for Git commit and push.