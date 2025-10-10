MealsApp API Documentation
Overview

MealsApp helps users plan meals based on inventory, macros, and personal goals.
It tracks pantry and fridge items, generates daily/weekly meal plans, and monitors nutritional intake.

Base URL: http://localhost:8080 (adjust for production)

Authentication: TBD (for future auth implementation)

1️⃣ User Endpoints
POST /user/create

Description: Create a new user profile.

Request Body:

{
"name": "John",
"email": "john@example.com",
"password": "secret",
"height": 70,
"startingWeight": 180,
"goalWeight": 170,
"weightLossPerWeek": "1 lb",
"weightGainPerWeek": "0 lb"
}


Response:

{
"status": "success",
"userId": 101
}


Errors:

400 Bad Request – missing or invalid fields

409 Conflict – email already exists

GET /user/{id}

Description: Retrieve user profile information.

Response:

{
"userId": 101,
"name": "John",
"email": "john@example.com",
"height": 70,
"startingWeight": 180,
"goalWeight": 170
}


Errors:

404 Not Found – user does not exist

2️⃣ Inventory Endpoints
POST /inventory/addItem

Description: Add items to the pantry or fridge.

Request Body:

{
"location": "pantry",
"items": [
{"name": "Chicken Breast", "quantity": 1, "unit": "lb"},
{"name": "Rice", "quantity": 2, "unit": "lb"}
]
}


Response:

{
"status": "success",
"addedItems": 2
}


Errors:

400 Bad Request – missing required fields

404 Not Found – location invalid

GET /inventory/{location}

Description: List all items in a specified location (pantry or fridge).

Response:

{
"location": "pantry",
"items": [
{"name": "Chicken Breast", "quantity": 1, "unit": "lb"},
{"name": "Rice", "quantity": 2, "unit": "lb"}
]
}


Errors:

404 Not Found – invalid location

PUT /inventory/updateItem

Description: Update quantities or remove items.

Request Body:

{
"location": "fridge",
"items": [
{"name": "Eggs", "quantity": 12, "unit": "count"}
]
}


Response:

{
"status": "success",
"updatedItems": 1
}


Errors:

400 Bad Request – invalid input

404 Not Found – item not found

3️⃣ Meal Planner Endpoints
POST /mealPlanner/generatePlan

Description: Generate a weekly meal plan based on inventory and user macros/goals.

Request Body:

{
"groceryItems": [
{"name": "Chicken Breast", "quantity": 1, "unit": "lb"},
{"name": "Rice", "quantity": 2, "unit": "lb"},
{"name": "Eggs", "quantity": 12, "unit": "count"}
]
}


Response:

{
"status": "success",
"meals": [
{
"mealName": "Lunch",
"ingredients": [
{"name": "Chicken Breast", "quantity": 0.5, "unit": "lb"},
{"name": "Rice", "quantity": 1, "unit": "lb"}
],
"calories": 600,
"protein": 45
},
{
"mealName": "Dinner",
"ingredients": [
{"name": "Eggs", "quantity": 4, "unit": "count"},
{"name": "Rice", "quantity": 1, "unit": "lb"}
],
"calories": 700,
"protein": 55
}
]
}


Errors:

400 Bad Request – invalid grocery items

422 Unprocessable Entity – cannot generate plan with given inventory

GET /mealPlanner/{userId}/history

Description: Retrieve past meal plans for a user.

Response:

{
"userId": 101,
"history": [
{"date": "2025-10-01", "calories": 2100, "protein": 120},
{"date": "2025-10-02", "calories": 2150, "protein": 125}
]
}


Errors:

404 Not Found – no meal history for user

4️⃣ Notes / Additional Features

Automatic Inventory Depletion: Track when pantry/fridge items are running low.

Macros & Goals: Plan meals according to daily calorie and protein targets.

Future Enhancements:

Support for dietary restrictions (vegetarian, keto, etc.)

User authentication & JWT-based security

Integration with recipe APIs for meal suggestions

5️⃣ Diagrams / Workflow (Markdown-compatible)

You can add images with:

![Inventory to Meal Plan Flow](images/inventory_to_plan.png)


Example flow: Inventory → Meal Planner → Meal Generation → History Tracking