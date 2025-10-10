# MealsApp Development Log

## Day 1 - 2025-10-09

### Summary
- Set up **IntelliJ IDEA 2025.2.3 (Ultimate)** with Java 17 (Adoptium Temurin).
- Created a **Spring Boot project** with the following initial structure:
    - `controller` package for REST endpoints
    - `domain` package containing `model` and `manager` subpackages
    - `repository` package for JPA repositories
- Configured dependencies for:
    - Spring Boot Web
    - Spring Data JPA
    - Lombok
    - H2 database (for initial testing)
    - PostgreSQL (planned for production)

### Key Tasks Completed
1. **Spring Boot Setup**
    - Verified JDK 17 configuration.
    - Created basic controller classes for user creation (`UserEndpoint`) and meal plan generation (`MealPlanController`).

2. **Domain Model**
    - Created `User` model with fields like name, email, height, startingWeight, goalWeight, dailyCalories, dailyProtein, etc.
    - Created `GroceryItem` model.
    - Started `GeneratePlanRequest` and `GeneratePlanResponse` classes for meal plan requests.

3. **Controller Endpoints**
    - POST `/mealPlanner/createUser` to receive user data.
    - POST `/mealPlanner/generatePlan` to receive grocery items and return a meal plan.

4. **Database Setup**
    - Decided to use **PostgreSQL (AWS Aurora compatible)** for production.
    - Used **H2 database** for local testing.
    - Configured `application.properties` for H2.
    - Created `app_users` table automatically with Hibernate.

5. **Project Structure Considerations**
    - Planning for TDD: created a base test for meal plan generation.
    - Discussion about response/request base classes to standardize API payloads.
    - Considered pantry and fridge tracking for users.
    - Brainstormed API endpoints for:
        - Create user
        - Get user info
        - Get past meals
        - Generate weekly meal plans

6. **Next Steps / Notes**
    - Start implementing persistence for `User` with `UserManager` calling `UserRepository`.
    - Implement unit tests for creating users and generating plans.
    - Add calculation logic for daily calories and protein.
    - Continue brainstorming features like pantry/fridge tracking, recipe sourcing, meal splitting, macros adherence.
    - Document endpoints and functionality using Markdown for now.

### Key Learnings / Issues
- PostgreSQL does not allow `user` as a table name; renamed to `app_users`.
- IntelliJ HTTP client not immediately available; might explore alternatives or Postman for endpoint testing.
- Base response/request classes will help standardize API responses.
