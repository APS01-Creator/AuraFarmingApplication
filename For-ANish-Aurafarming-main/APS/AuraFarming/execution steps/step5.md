# Step 5 - Farm and Plot Management

## Goal
Attach farms and plots to farmers (one-to-many).

## Files for this step
- view/farm_plot.fxml
- controller/FarmPlotController.java
- model/nouns/Farm.java
- model/nouns/Plot.java
- model/enums/SoilType.java
- model/enums/IrrigationType.java
- model/dao/FarmDao.java
- services/FarmPlotService.java
- data storage/farms.dat

## Build Sequence
1. Create Farm and Plot models.
2. Connect FarmerProfile -> ArrayList<Farm>.
3. Connect Farm -> ArrayList<Plot>.
4. Build farm_plot.fxml for create/edit plot.
5. Persist farms/plots to file via FarmDao.

## Completion Check
- Farm linked to correct farmer.
- Multiple plots can be added.
- Data reload preserves relationships.
