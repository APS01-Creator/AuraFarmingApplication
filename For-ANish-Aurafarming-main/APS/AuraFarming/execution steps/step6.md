# Step 6 - Crop Planning and Advisory

## Goal
Create crop plans and validate season suitability.

## Files for this step
- view/crop_plan.fxml
- controller/CropPlanController.java
- model/nouns/CropPlan.java
- model/nouns/SeasonRule.java
- model/enums/SeasonMonth.java
- model/dao/CropPlanDao.java
- services/CropAdvisoryService.java
- model/dto/CropAdvisoryDto.java
- data storage/crop_plans.dat
- data storage/season_rules.txt

## Build Sequence
1. Prepare season_rules.txt mapping crop to allowed months.
2. Build crop plan form with VBox (crop, plot, month, expected yield).
3. Validate selected month with season rules.
4. Save crop plan and show advisory message.

## Completion Check
- Suitable crop-month shows success advisory.
- Mismatch shows warning advisory.
- Crop plan persists in file.
