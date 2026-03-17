# Step 3 - Login and Role Routing

## Goal
Enable login and route user to role-appropriate scene.

## Files for this step
- view/login.fxml
- controller/LoginController.java
- model/dao/UserDao.java
- model/dto/LoginRequestDto.java
- model/dto/LoginResponseDto.java
- services/AuthService.java
- utils/HashUtil.java
- data storage/users.dat

## Build Sequence
1. Prepare sample users in users.dat (admin/officer/farmer).
2. Implement HashUtil for password hash compare.
3. Build login.fxml with VBox.
4. Implement role selection and authentication in LoginController/AuthService.
5. Route to dashboard based on Role enum.

## Completion Check
- Correct login routes to correct home scene.
- Invalid login shows error.
- No plain password stored.
