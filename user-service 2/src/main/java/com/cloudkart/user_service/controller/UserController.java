package com.cloudkart.user_service.controller;

import com.cloudkart.user_service.dto.UserRequest;
import com.cloudkart.user_service.dto.UserResponse;
import com.cloudkart.user_service.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    UserService userService;

    @Autowired
    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping
    public String saveUser(@Valid @RequestBody UserRequest userRequest){
        try {
            return userService.saveUser(userRequest);
        }catch(Exception e){
            System.out.println(e.getMessage());
            return "There is an issue saving the user";
        }
    }

    @GetMapping
    public List<UserResponse> getAllUsers(){
        try {
            return userService.getAllUsers();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        return userService.getAllUsers();
    }

}
