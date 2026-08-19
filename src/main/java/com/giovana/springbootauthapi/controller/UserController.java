package com.giovana.springbootauthapi.controller;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.giovana.springbootauthapi.dto.CreateUserRequest;
import com.giovana.springbootauthapi.dto.UserResponse;
import com.giovana.springbootauthapi.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping
    public List<UserResponse> findAll(){
        return userService.findAll();
    }

    @PostMapping
    public UserResponse create(@Valid @RequestBody CreateUserRequest request){
        return userService.create(request);
    }
}
