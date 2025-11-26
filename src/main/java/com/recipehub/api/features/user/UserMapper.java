package com.recipehub.api.features.user;

import com.recipehub.api.features.user.dto.UserRequest;
import com.recipehub.api.features.user.dto.UserResponse;
import com.recipehub.api.features.user.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(UserRequest request) {
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        return user;
    }

    public UserResponse toResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setDateRegister(user.getDateRegister());
        return response;
    }
}