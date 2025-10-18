package com.cloudkart.user_service.service;

import com.cloudkart.user_service.dto.UserRequest;
import com.cloudkart.user_service.dto.UserResponse;
import com.cloudkart.user_service.model.User;
import com.cloudkart.user_service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    UserRepository userRepository;

    public String saveUser(UserRequest request){
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setRole(request.getRole());
        userRepository.save(user);
        return "The user is saved";
    }

    @Override
    public List<UserResponse> getAllUsers(){
        return userRepository.findAll()
                        .stream().map(user -> new UserResponse(
                                user.getId(),
                        user.getName(),
                        user.getEmail(),
                        user.getRole()
                )).collect(Collectors.toList());
    }
}
