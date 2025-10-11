package org.example.mealsapp.dtos.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.mealsapp.controller.rs.base.BaseRequest;
import org.example.mealsapp.domain.user.model.User;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateUserRequest extends BaseRequest {
    private User user;
}
