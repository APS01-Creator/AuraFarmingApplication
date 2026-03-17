# Step 8 - Weather Alerts and Dashboard Aggregation

## Goal
Generate risk alerts from weather files and show officer dashboard summary.

## Files for this step
- view/weather_alert.fxml
- controller/WeatherAlertController.java
- model/nouns/WeatherRecord.java
- model/dao/WeatherDao.java
- services/WeatherAlertService.java
- model/dto/WeatherAlertDto.java
- view/officer_dashboard.fxml
- controller/OfficerDashboardController.java
- data storage/weather_data.txt

## Build Sequence
1. Create weather parser from weather_data.txt.
2. Apply simple threshold rules (rain, temperature).
3. Show risk list in weather_alert.fxml.
4. Build officer dashboard cards:
   - Total farmers
   - Active crop plans
   - Today anomalies
   - Latest weather alerts

## Completion Check
- Alerts generated from local file.
- Dashboard loads aggregate counts.
