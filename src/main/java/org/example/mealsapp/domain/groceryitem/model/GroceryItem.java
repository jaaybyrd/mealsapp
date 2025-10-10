package org.example.mealsapp.domain.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@Data
@NoArgsConstructor
@RestController
public class GroceryItem {
    private String name;
    private double quantity;
    private String unit;

}
