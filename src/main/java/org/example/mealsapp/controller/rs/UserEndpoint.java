package org.example.mealsapp.controller.rs;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.mealsapp.controller.rs.base.BaseResponse;
import org.example.mealsapp.domain.user.manager.UserManager;
import org.example.mealsapp.dtos.user.CreateUserRequest;
import org.example.mealsapp.dtos.user.CreateUserResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
@Tag(name = "User Endpoint", description = "Endpoint for user operations")
public class UserEndpoint {
    public final UserManager userManager;

    public UserEndpoint(UserManager userManager) {
        this.userManager = userManager;
    }

    @PostMapping(value="/createUser", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Create User", description = "Creates a new user in the system")
    public ResponseEntity<BaseResponse<CreateUserResponse>> createUser(@RequestBody CreateUserRequest request) {
        try {
            CreateUserResponse createdUser = userManager.createUser(request);
            return BaseResponse.buildResponse(createdUser, HttpStatus.OK);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
