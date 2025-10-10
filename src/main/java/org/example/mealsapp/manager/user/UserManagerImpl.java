package org.example.mealsapp.manager.user;

import org.example.mealsapp.domain.user.manager.UserManager;
import org.example.mealsapp.domain.user.model.CreateUserRequest;
import org.example.mealsapp.domain.user.model.CreateUserResponse;
import org.example.mealsapp.domain.user.model.User;
import org.example.mealsapp.mapper.user.UserMapper;
import org.example.mealsapp.repository.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserManagerImpl implements UserManager {
    private final UserRepository userRepository;
    @Autowired
    private final UserMapper userMapper;

    @Autowired
    public UserManagerImpl(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public CreateUserResponse createUser(CreateUserRequest user) {

        return null;
    }
}
