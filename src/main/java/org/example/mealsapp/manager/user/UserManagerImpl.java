package org.example.mealsapp.manager.user;

import org.example.mealsapp.domain.user.manager.UserManager;
import org.example.mealsapp.domain.user.model.User;
import org.example.mealsapp.repository.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserManagerImpl implements UserManager {
    private final UserRepository userRepository;

    @Autowired
    public UserManagerImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public String createUser(User user) {
        return "";
    }
}
