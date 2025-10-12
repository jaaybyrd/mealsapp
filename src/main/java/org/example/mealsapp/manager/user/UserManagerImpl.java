package org.example.mealsapp.manager.user;

import org.example.mealsapp.domain.user.manager.UserManager;
import org.example.mealsapp.domain.user.model.User;
import org.example.mealsapp.domain.user.model.UserResponse;
import org.example.mealsapp.dtos.user.CreateUserRequest;
import org.example.mealsapp.dtos.user.CreateUserResponse;
import org.example.mealsapp.mapper.user.UserMapper;
import org.example.mealsapp.repository.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
    @Transactional
    public CreateUserResponse createUser(CreateUserRequest request) {
        User createdUser = userMapper.toCreatedUser(request);
        User savedUser = userRepository.save(createdUser);
        System.out.println(savedUser.getId());
        UserResponse userResponse = new UserResponse(savedUser);

        return userMapper.toCreateUserResponse(userResponse);
    }

}
