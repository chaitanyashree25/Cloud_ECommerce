package com.cloudkart.user_service.service;

import com.cloudkart.user_service.dto.UserRequest;
import com.cloudkart.user_service.dto.UserResponse;

import java.util.List;

public interface UserService {

    public String saveUser(UserRequest request);

    public List<UserResponse> getAllUsers();
}
