# Project Documentation

## 1. Architecture
1. Presentation Layer
- JavaFX views in FXML
- Controllers handle UI events only

2. Service Layer
- Business rules and role authorization checks

3. Persistence Layer
- DAO pattern with serialized `.dat` and CSV `.csv`

4. DTO Layer
- Reduced payload objects for UI lists/previews

## 2. Security and Data Integrity
1. Passwords stored as SHA-256 hash.
2. Audit entries written for key actions.
3. Try-with-resources used in file utility operations.
4. Duplicate farmer detection by normalized name and phone.

## 3. Scene Catalog
1. login.fxml
2. user_management.fxml
3. registration.fxml
4. crop_planning.fxml
5. yield_logging.fxml
6. market_prices.fxml
7. reporting.fxml

## 4. Role Guardrails
1. Admin full control.
2. Officer operational-only control.
3. Farmer self-scope only.

## 5. Reporting Rules
1. Preview must be generated before export.
2. Farmer role export blocked.
3. Export output goes to export results folder.

## 6. Responsive Behavior
1. Primary stage has minimum dimensions.
2. SplitPane used in analytics scene for adaptive layout.
3. TableView and TextArea use grow priority in VBox.

## 7. Known Student-Level Assumptions
1. Single-user desktop session.
2. File consistency depends on orderly app shutdown.
3. No concurrent locking layer implemented.
