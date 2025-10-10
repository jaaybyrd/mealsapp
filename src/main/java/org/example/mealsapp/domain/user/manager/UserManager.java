package org.example.mealsapp.domain.user.manager;

import org.example.mealsapp.domain.user.model.CreateUserRequest;
import org.example.mealsapp.domain.user.model.CreateUserResponse;
import org.example.mealsapp.domain.user.model.User;
import org.example.mealsapp.exception.user.UserCreationException;

public interface UserManager {
    CreateUserResponse createUser(CreateUserRequest request) throws UserCreationException;
}
