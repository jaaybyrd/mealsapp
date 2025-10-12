package org.example.mealsapp.mapper.user;

import org.example.mealsapp.domain.user.model.User;
import org.example.mealsapp.dtos.user.CreateUserRequest;
import org.example.mealsapp.dtos.user.CreateUserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;


@Mapper(componentModel = "spring")
public abstract class UserMapper {

    @Autowired
    protected PasswordEncoder passwordEncoder;

    @Mapping(target = "password", expression = "java(passwordEncoder.encode(requestUser.getUser().getPassword()))")
    public abstract User toCreatedUser(CreateUserRequest requestUser);

    public abstract CreateUserResponse toCreateUserResponse(User user);
}
