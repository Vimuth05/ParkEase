
# ParkEase – Daily Development Log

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

## *24 December 2026*

**Work Completed:**
- Added Bean Validation annotations to the ParkingSlot model using `@NotBlank`.
- Configured validation for the `slotId`, `slotNumber` and `vehicleType` fields.
- Enabled request validation in the ParkingSlotController using `@Valid`.
- Applied validation to both POST and PUT REST API endpoints.
- Tested the validation functionality through Swagger UI.
- Verified that invalid requests are rejected with HTTP 400 Bad Request responses.
- Verified that valid parking slot details are accepted successfully.

**API Testing Performed:**
- POST – Tested creating a parking slot with an empty slot ID.
- POST – Tested creating a parking slot with an empty slot number.
- POST – Successfully created a parking slot with valid details.
- Verified the expected HTTP 400 responses for invalid input.
- Verified the HTTP 200 response for valid input.

**Challenges Faced:**
- Ensured that validation annotations were correctly applied to the model fields.
- Configured `@Valid` in the controller to activate request validation.
- Verified the validation behaviour using different input scenarios in Swagger UI.

**Outcome:**
- Successfully implemented basic input validation for parking slots.
- Prevented empty or blank values from being accepted for required fields.
- Confirmed that invalid requests return HTTP 400 Bad Request.
- Confirmed that valid parking slot requests are processed successfully.
- Successfully tested the validation functionality through Swagger UI.
