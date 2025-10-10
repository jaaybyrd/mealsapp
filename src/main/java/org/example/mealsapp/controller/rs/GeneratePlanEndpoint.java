package org.example.mealsapp.controller;

import org.example.mealsapp.domain.generateplanresponse.model.GeneratePlanResponse;
import org.example.mealsapp.domain.groceryitem.model.GroceryItem;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

public class MeanPlanController {
    @RestController
    @RequestMapping(value = "mealPlanner")
    public static class MealPlanController {
        @PostMapping(value = "/generatePlan")
        public GeneratePlanResponse generatePlan(@RequestBody List<GroceryItem> groceryItems) {
            try {
                return new GeneratePlanResponse();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

    }
}
