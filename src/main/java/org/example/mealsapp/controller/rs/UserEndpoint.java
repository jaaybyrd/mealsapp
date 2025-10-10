package org.example.mealsapp.controller.rs;

import org.example.mealsapp.controller.rs.base.BaseRequest;
import org.example.mealsapp.controller.rs.base.BaseResponse;
import org.example.mealsapp.controller.rs.base.ResponseImpl;
import org.example.mealsapp.domain.user.model.CreateUserRequest;
import org.example.mealsapp.domain.user.model.CreateUserResponse;
import org.example.mealsapp.domain.user.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserEndpoint {
    @PostMapping(value="/createUser")
    public ResponseEntity<BaseResponse<CreateUserResponse>> createUser(@RequestBody CreateUserRequest request) {
        try {
            return BaseResponse.buildResponse(new CreateUserResponse(), HttpStatus.OK);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
