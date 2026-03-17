# Step 9 - Reporting, Export, Backup, and Audit

## Goal
Complete reporting/export and resilience features for rubric coverage.

## Files for this step
- view/reports.fxml
- controller/ReportController.java
- services/ReportService.java
- model/dto/ReportRowDto.java
- view/backup_restore.fxml
- controller/BackupRestoreController.java
- services/BackupService.java
- model/dao/BackupDao.java
- model/dao/AuditDao.java
- data storage/audit_log.txt
- export results/*

## Build Sequence
1. Generate farmer/crop/price summary DTO lists.
2. Export to csv/txt in export results folder.
3. Build backup process for .dat/.csv/.txt files.
4. Build restore process by selected backup snapshot.
5. Ensure all create/update/delete operations append audit entries.

## Completion Check
- Reports export successfully.
- Backup snapshot created.
- Restore process works.
- Audit trail is append-only.
