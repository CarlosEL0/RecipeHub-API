package com.recipehub.api.features.user.service;

import com.recipehub.api.features.user.dto.UserRequest;
import com.recipehub.api.features.user.dto.UserResponse;
import java.util.List;

public interface IUserService {
    List<UserResponse> getAllUsers();
    UserResponse getUserById(Long id);
    UserResponse createUser(UserRequest request);
}