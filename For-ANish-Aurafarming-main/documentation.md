# Smart AgriNepal Cooperative Management System
## System Documentation (SRS + Build Blueprint)

## 1. Brief System Definition
Smart AgriNepal Cooperative Management System is an offline-first desktop application for Janasewa Krishi Sahakari (Chitwan, Dang, Rupandehi). The system manages farmer records, farms/plots, crop planning, market prices, weather risk alerts, reporting, and backup/audit operations using local file handling only.

This documentation is aligned to:
- Assignment question in ap_question.txt
- Existing analysis in Full System Analysis.txt
- Rubric expectations (Part A and Part B)
- Syllabus limits (JavaFX, Scene Builder, .fxml, OOP, CRUD, file handling, MVC, DAO, DTO)

## 2. Scope Boundaries (Rubric + Syllabus Match)
### In Scope
- Desktop JavaFX app with .fxml views and controllers
- MVC architecture
- DAO redesigned for file storage (text/csv/binary/object serialization)
- DTO for lightweight data transfer to UI tables
- OOP concepts: encapsulation, inheritance, polymorphism, abstraction, interfaces
- Collections: ArrayList, HashMap (basic usage)
- Exception handling and validation
- CRUD for core entities
- Offline-only operation

### Out of Scope
- SQL/NoSQL/cloud databases
- Web APIs/web services/REST endpoints
- Mobile app
- Real-time internet integrations
- Advanced frameworks outside syllabus

## 3. System Thinking View
### 3.1 System Context
Inputs:
- User actions from JavaFX UI (form submissions, button events)
- Local files (users, farmer records, crop plans, market prices, weather data)

Processing:
- Validation rules
- Role-based checks
- Business rules (season suitability, duplicate detection, anomaly checks)

Outputs:
- Updated local files
- UI feedback (success/warning/error)
- Reports/export files
- Audit logs and backup snapshots

### 3.2 Main Components
1. View Layer (.fxml): UI screens designed in Scene Builder
2. Controller Layer: Handles events and delegates logic to services
3. Service Layer: Business rules and orchestration
4. DAO Layer: File I/O CRUD for each entity
5. DTO Layer: Lightweight objects for table/list views
6. Model Layer: Domain classes and enums
7. Utility Layer: Validation, file path helper, hashing, logger
8. Storage Layer: Local .dat/.csv/.txt files

### 3.3 Component Interaction Flow
1. User fills form in .fxml screen.
2. Controller reads values, applies basic checks, and calls Service.
3. Service validates business rules and calls DAO.
4. DAO reads/writes local files.
5. Service returns status/message/DTO.
6. Controller updates view and writes audit entry.

## 4. Core Modules and How They Work Together
1. User Management
- Handles login, role assignment, and access control.
- Depends on User DAO + Role enum + credential utilities.

2. Farmer Profile Management
- CRUD for farmer records with duplicate checks and safe delete.
- Depends on Farmer DAO, Farmer DTO, Validation utility, Audit logger.

3. Farm and Plot Management
- One-to-many relation: Farmer -> Farms -> Plots.
- Depends on Farm/Plot DAO and farmer context.

4. Crop Planning and Advisory
- Creates crop plans and checks season suitability.
- Depends on SeasonRule model, CropPlan DAO, advisory service.

5. Market Price Management
- Stores district-wise daily prices and supports trend summary.
- Depends on MarketPrice DAO and summary DTO.

6. Weather Risk Alerts
- Reads local weather file and generates risk flags.
- Depends on Weather DAO and rule-check service.

7. Reporting and Export
- Exports farmer/crop/price summaries to csv/txt.
- Depends on DTOs and exporter service.

8. Backup, Restore, Audit Logging
- Backup of all storage files and restore operations.
- Append-only audit log for accountability.

9. Additional Module (In-Syllabus): Officer Dashboard
- Aggregates key counts and warning cards from modules 4, 5, 6.
- Read-only aggregation; no advanced analytics engine.

## 5. OOP + Pattern Mapping (Simple, Student-Friendly)
- Encapsulation: private fields + getters/setters in model classes.
- Inheritance: User as abstract/base class; Admin, Officer, Farmer as subclasses.
- Polymorphism: currentUser behavior based on role-specific methods.
- Abstraction: DAO interfaces hide file read/write details.
- Interface: Exportable interface for report exporters.

Patterns:
- MVC: .fxml (View), Controller classes (Controller), Model/Service/DAO (Model side)
- DAO: file-based persistence per entity
- DTO: table-friendly data projections (FarmerSummaryDTO, PriceTrendDTO)
- Singleton (optional but simple): AuditLogger instance

## 6. Basic UI and Styling Strategy (Within Scope)
Allowed styling methods:
- Inline style in .fxml controls
- Shared JavaFX css file referenced by .fxml (still JavaFX scope)
- Controller-based dynamic style class changes for validation states

Beginner-safe style rules:
- Consistent spacing: use VBox with spacing and padding
- Clear hierarchy: title label, section label, form fields, action buttons
- Validation colors: green success, orange warning, red error
- Simple card layout: VBox inside AnchorPane/BorderPane when needed

Note on layout:
- You already know VBox, so all form screens can be built with VBox first.
- Other useful layouts (brief):
  - HBox: puts items in one row.
  - GridPane: good for aligned label-field forms.
  - BorderPane: top/left/center regions for dashboard style.
Use them only where needed; VBox-first is fully acceptable.

## 7. Package Tree Hierarchy (Including Planned Class Files)
Proposed package root: com.aurafarming

```text
APS/
  AuraFarming/
    model/
      nouns/
        User.java
        Admin.java
        CooperativeOfficer.java
        FarmerUser.java
        FarmerProfile.java
        Farm.java
        Plot.java
        CropPlan.java
        MarketPrice.java
        WeatherRecord.java
        AuditEntry.java
        SeasonRule.java
        BackupRecord.java
      enums/
        Role.java
        District.java
        CropType.java
        SeasonMonth.java
        SoilType.java
        IrrigationType.java
        AlertLevel.java
        AccountStatus.java
      dao/
        BaseDao.java
        UserDao.java
        FarmerDao.java
        FarmDao.java
        CropPlanDao.java
        MarketPriceDao.java
        WeatherDao.java
        AuditDao.java
        BackupDao.java
      dto/
        LoginRequestDto.java
        LoginResponseDto.java
        FarmerSummaryDto.java
        FarmerDetailsDto.java
        FarmSummaryDto.java
        CropAdvisoryDto.java
        PriceTrendDto.java
        WeatherAlertDto.java
        ReportRowDto.java
    view/
      login.fxml
      registration.fxml
      farmer_list.fxml
      farm_plot.fxml
      crop_plan.fxml
      market_price.fxml
      weather_alert.fxml
      reports.fxml
      backup_restore.fxml
      officer_dashboard.fxml
    controller/
      LoginController.java
      RegistrationController.java
      FarmerController.java
      FarmPlotController.java
      CropPlanController.java
      MarketPriceController.java
      WeatherAlertController.java
      ReportController.java
      BackupRestoreController.java
      OfficerDashboardController.java
    services/
      AuthService.java
      FarmerService.java
      FarmPlotService.java
      CropAdvisoryService.java
      MarketPriceService.java
      WeatherAlertService.java
      ReportService.java
      BackupService.java
      AuditService.java
    utils/
      ValidationUtil.java
      FilePathUtil.java
      HashUtil.java
      DateTimeUtil.java
      CsvUtil.java
      AuditLogger.java
      DuplicateChecker.java
    data storage/
      users.dat
      farmers.dat
      farms.dat
      crop_plans.dat
      market_prices.csv
      weather_data.txt
      audit_log.txt
      season_rules.txt
    export results/
      farmer_reports/
      crop_reports/
      market_reports/
    execution steps/
      step1.md
      step2.md
      step3.md
      step4.md
      step5.md
      step6.md
      step7.md
      step8.md
      step9.md
      step10.md
```

## 8. Data Object Relationships
- User (abstract) -> Admin / CooperativeOfficer / FarmerUser
- FarmerProfile 1 -> many Farm
- Farm 1 -> many Plot
- FarmerProfile 1 -> many CropPlan (through selected Plot)
- CropType + SeasonRule -> advisory result
- District + CropType + Date -> MarketPrice
- WeatherRecord -> WeatherAlertDto

## 9. Non-Functional Goals (Rubric-Sensitive)
- Reliability: try-with-resources for every file operation
- Performance: load essential DTO table data quickly for around 1200 farmers
- Maintainability: modular packages and clear naming
- Usability: simple and consistent JavaFX forms
- Portability: Java 17 + JavaFX runtime

## 10. Scene-by-Scene Development Principle
Development approach:
- Bottom-up dependencies first (models, enums, dao contracts, basic utils)
- Then scene-by-scene implementation
- Each scene includes: fxml + controller + service + dao integration + storage file mapping + test checklist

First scene priority:
- registration.fxml
- RegistrationController
- dependent model/service/dao/dto/util files needed for registration only

## 11. Testing and Validation Strategy (Within Student Level)
- Manual test checklist per scene
- Positive and negative form validation tests
- CRUD cycle test for each module
- Basic file integrity checks after create/update/delete
- Exception handling checks (missing file, invalid input)

## 12. Additional Creative Features (In Scope) + Implementation Strategy
### Feature A: Field Validation Status Indicator
- Add small label beside each input (OK / Invalid).
- Implementation: controller validation methods + style classes in JavaFX.

### Feature B: District Filter Quick Toggle
- Add district ComboBox in dashboard and farmer list.
- Implementation: filtered ArrayList in service layer.

### Feature C: Recent Activity Panel
- Show latest 10 audit entries on dashboard.
- Implementation: read last lines from audit_log.txt via AuditDao.

### Feature D: Soft Theme Styling Pack
- Add one JavaFX css file with consistent colors, spacing, and button styles.
- Implementation: attach css in each .fxml root node.

### Feature E: Export Preview Before Save
- Show preview text area before writing report file.
- Implementation: DTO -> string builder -> preview panel -> export action.

These features are intentionally limited to syllabus-safe JavaFX, controller logic, file handling, and OOP patterns.
