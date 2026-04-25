package org.example.mealsapp.mapper.user;

import org.example.mealsapp.domain.user.model.User;
import org.example.mealsapp.domain.user.model.UserProfile;
import org.example.mealsapp.dtos.user.UserProfileResponse;
import org.example.mealsapp.dtos.user.CreateUserRequest;
import org.example.mealsapp.dtos.user.CreateUserResponse;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;


@Mapper(componentModel = "spring")
public abstract class UserMapper {

    @Autowired
    protected PasswordEncoder passwordEncoder;

    @Mapping(target = "password", expression = "java(passwordEncoder.encode(requestUser.getPassword()))")
    @Mapping(target = "profile", ignore = true)
    public abstract User toCreatedUser(CreateUserRequest requestUser);

    @Mapping(target = "id", ignore = true)
    public abstract UserProfile toUserProfile(User user);

    @AfterMapping
    protected void linkUProfile(User user, @MappingTarget UserProfile profile) {
        profile.setUser(user);
    }

    public CreateUserResponse toCreateUserResponse() {
        return new CreateUserResponse("User created successfully");
    }
}
