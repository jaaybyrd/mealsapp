package org.example.mealsapp.domain.user.manager;

import org.example.mealsapp.dtos.user.CreateUserRequest;
import org.example.mealsapp.dtos.user.CreateUserResponse;
import org.example.mealsapp.exception.user.UserCreationException;

public interface UserManager {
    CreateUserResponse createUser(CreateUserRequest request) throws UserCreationException;
}
