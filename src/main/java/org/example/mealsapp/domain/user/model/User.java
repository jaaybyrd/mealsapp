package org.example.mealsapp.domain.user.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="app_users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String password;
    private double height;
    private double startingWeight;
    private double goalWeight;
    private double weightLossPerWeek;
    private double weightGainPerWeek;
    private int dailyCalories;
    private int dailyProtein;
}
