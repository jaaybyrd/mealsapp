package org.example.mealsapp.domain.groceryitem.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GroceryItem {
    private String name;
    private double quantity;
    private String unit;

}
