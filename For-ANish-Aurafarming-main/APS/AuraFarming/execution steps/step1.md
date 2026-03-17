# Step 1 - Project Skeleton and Base Dependencies

## Goal
Set up the project skeleton and base components required by all scenes.

## Build Sequence
1. Create package folders: model/nouns, model/enums, model/dao, model/dto, controller, view, services, utils.
2. Add base enums first:
   - Role
   - District
   - CropType
   - AccountStatus
3. Add base model inheritance:
   - User (abstract)
   - Admin
   - CooperativeOfficer
   - FarmerUser
4. Add shared utility classes:
   - ValidationUtil
   - FilePathUtil
   - DateTimeUtil
5. Add base DAO contract:
   - BaseDao<T>

## Why first
Everything else depends on common enums, base user types, and utility/DAO contracts.

## Completion Check
- Packages exist.
- Base enums compile.
- User inheritance structure compiles.
- BaseDao contract ready.
