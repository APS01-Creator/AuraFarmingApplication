# Step 7 - Market Price Management

## Goal
Capture district-wise daily crop prices and show simple trend outputs.

## Files for this step
- view/market_price.fxml
- controller/MarketPriceController.java
- model/nouns/MarketPrice.java
- model/dao/MarketPriceDao.java
- services/MarketPriceService.java
- model/dto/PriceTrendDto.java
- data storage/market_prices.csv

## Build Sequence
1. Build form fields: district, crop, date, price.
2. Save records to market_prices.csv.
3. Retrieve and show table list.
4. Compute simple trend summary (daily/7-day average).
5. Highlight anomaly values by threshold rule.

## Completion Check
- Price records save and reload correctly.
- Trend summary appears.
- Threshold warning visible.
