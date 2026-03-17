# Step 4 - Farmer List and CRUD Management

## Goal
Manage farmer records with list, update, search, soft delete.

## Files for this step
- view/farmer_list.fxml
- controller/FarmerController.java
- model/dto/FarmerSummaryDto.java
- services/FarmerService.java (extend)
- model/dao/FarmerDao.java (extend)

## Build Sequence
1. Build table view in farmer_list.fxml.
2. Load FarmerSummaryDto list from service.
3. Add search by name/id/district.
4. Add update action.
5. Add soft delete (status change, not physical remove).
6. Write audit trail for update/delete.

## Completion Check
- CRUD works.
- Search works.
- Soft delete visible in status field.
