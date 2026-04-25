package org.example.mealsapp.dtos.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.mealsapp.domain.user.model.User;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserProfileResponse {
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
}