# Step 2 - Registration Scene (Scene 1)

## Goal
Implement registration scene end-to-end before moving to other scenes.

## Files for this step
- view/registration.fxml
- controller/RegistrationController.java
- model/nouns/FarmerProfile.java
- model/dto/FarmerDetailsDto.java
- model/dao/FarmerDao.java
- services/FarmerService.java
- utils/DuplicateChecker.java
- data storage/farmers.dat
- data storage/audit_log.txt

## UI (VBox-first)
1. Build registration.fxml with VBox:
   - Full Name
   - Phone
   - District
   - Address
   - Save / Clear buttons
   - Feedback label
2. Keep layout simple and readable.

## Logic sequence
1. Controller reads input.
2. ValidationUtil checks required fields.
3. FarmerService checks duplicates.
4. FarmerDao writes to farmers.dat.
5. Audit log entry added.
6. Controller shows success/error feedback.

## Completion Check
- Registration creates a farmer record in file.
- Duplicate is blocked.
- Error handling works for invalid input.
- Audit entry written.
