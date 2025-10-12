package org.example.mealsapp.dtos.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.mealsapp.domain.user.model.User;
import org.example.mealsapp.domain.user.model.UserResponse;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateUserResponse {
    private String message;
    private UserResponse user;
}
