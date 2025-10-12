package org.example.mealsapp.domain.user.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private double height;
    private double startingWeight;
    private double goalWeight;
    private double weightLossPerWeek;
    private double weightGainPerWeek;
    private int dailyCalories;
    private int dailyProtein;

    public UserResponse(User savedUser) {
        this.id = savedUser.getId();
        this.name = savedUser.getName();
        this.email = savedUser.getEmail();
        this.height = savedUser.getHeight();
        this.startingWeight = savedUser.getStartingWeight();
        this.goalWeight = savedUser.getGoalWeight();
        this.weightLossPerWeek = savedUser.getWeightLossPerWeek();
        this.weightGainPerWeek = savedUser.getWeightGainPerWeek();
        this.dailyCalories = savedUser.getDailyCalories();
        this.dailyProtein = savedUser.getDailyProtein();
    }
}