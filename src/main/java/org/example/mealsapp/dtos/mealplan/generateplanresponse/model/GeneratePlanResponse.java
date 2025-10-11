package org.example.mealsapp.dtos.mealplan.generateplanresponse.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GeneratePlanResponse {
    private String status;
    private String name;
    private String description;
}
