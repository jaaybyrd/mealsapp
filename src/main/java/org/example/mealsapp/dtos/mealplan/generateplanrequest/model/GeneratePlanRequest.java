package org.example.mealsapp.dtos.mealplan.generateplanrequest.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.mealsapp.domain.groceryitem.model.GroceryItem;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GeneratePlanRequest {
    public List<GroceryItem> groceryItems;

}
