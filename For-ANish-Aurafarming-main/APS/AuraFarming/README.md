# AuraFarming Project

## 1. Project Summary
AuraFarming is an offline-first JavaFX desktop application for cooperative management, implemented with MVC + DAO + DTO and file-based persistence only.

## 2. Technology Constraints (Strict)
1. Java 17
2. JavaFX + FXML (Scene Builder friendly)
3. MVC architecture
4. DAO for persistence
5. DTO for UI/table transfer
6. Local file storage only (no SQL/cloud/web services)

## 3. Role-Based Control Matrix
1. Admin (Full control)
- User management (create users and assign roles)
- Operational modules and export access
- System-wide visibility

2. Officer (Operational control)
- Registration, crop planning, yield logging, market prices, reporting preview
- No officer/admin account management

3. Farmer (Self-scope only)
- Default landing to crop planning
- Can create/view only own crop plans
- Read-only visibility in yield and market screens
- No full report export

## 4. Default Landing Pages by Role
1. Admin -> User Management
2. Officer -> Yield Logging
3. Farmer -> Crop Planning

## 5. UX Decisions
1. ComboBox used for constrained inputs (Role, District, Crop, Season).
2. Role-based field locking in controller initialize methods.
3. Read-only displays for farmer in restricted modules.
4. Preview-before-export workflow in reporting scene.
5. Chart analytics in market prices scene:
- Pie chart: crop distribution
- Bar chart: average price by district

## 6. Localization Rule
Nepali season transliteration is shown with English equivalents in brackets.
Example: Baisakh [Apr-May], Ashadh [Jun-Jul], Kartik [Oct-Nov].

## 7. Project Structure
1. src/main/java/com/aurafarming
- controller
- dao
- dto
- model/enums
- model/nouns
- services
- util

2. src/main/resources/com/aurafarming
- view/*.fxml
- style/app.css

3. data storage
- users.dat
- farmers.dat
- crop_plans.dat
- yield_logs.dat
- market_prices.csv
- audit_log.txt

4. export results
- generated report files

## 8. Run in IntelliJ (Clear Steps)
1. Open [APS/AuraFarming](.) as Maven project.
2. Ensure JDK = 17.
3. Maven reload.
4. Run Maven goal: javafx:run.
5. Login with seeded users:
- admin / admin123
- officer / officer123
- farmer1 / farmer123

## 9. Packaging Guidance
### 9.1 Runnable JAR (project classes)
1. Command: mvn clean package
2. Artifact: target/aura-farming-1.0.0.jar
3. Run note: JavaFX runtime modules are required at launch time.

### 9.2 jlink Runtime Image Guidance
1. Use JavaFX Maven plugin jlink goal from project root:
- mvn clean javafx:jlink
2. If environment supports jlink packaging, run generated launcher under target image output.
3. If jlink is unavailable in your machine setup, use `mvn javafx:run` in IntelliJ for grading demo.

## 10. Implementation Mapping (Step 1 to Step 10)
1. Step 1: Maven + core architecture scaffold
2. Step 2: Registration scene and farmer CRUD create
3. Step 3: Login and role routing
4. Step 4: Farmer role-safe operations and summaries
5. Step 5: Core operational model persistence
6. Step 6: Crop planning + advisory logic
7. Step 7: Market price module + analytics charts
8. Step 8: Yield logging + role-safe display
9. Step 9: Reporting preview/export restrictions
10. Step 10: Styling polish + navigation + deliverability docs

## 11. References
1. ITS66704 assignment question (ap_question.txt)
2. Full analysis source (Full System Analysis.txt)
3. Fowler, M. - Patterns of Enterprise Application Architecture (layered/MVC ideas)
4. Gamma et al. - Design Patterns (DAO/Singleton concepts in educational context)
