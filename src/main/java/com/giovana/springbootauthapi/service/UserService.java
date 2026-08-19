package com.giovana.springbootauthapi.service;

import com.giovana.springbootauthapi.dto.UserResponse;
import com.giovana.springbootauthapi.entity.User;
import com.giovana.springbootauthapi.enums.Role;
import com.giovana.springbootauthapi.enums.UserStatus;
import com.giovana.springbootauthapi.repository.UserRepository;
import com.giovana.springbootauthapi.dto.CreateUserRequest;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<UserResponse> findAll(){
        return userRepository.findAll()
                .stream()
                .map(user -> new UserResponse(
                        user.getId(),
                        user.getName(),
                        user.getEmail(),
                        user.getRole(),
                        user.getStatus()
                ))
                .toList();
    }

    public UserResponse create(CreateUserRequest request){
        String passwordHash = passwordEncoder.encode(request.getPassword());

        User user = new User(
                request.getName(),
                request.getEmail(),
                passwordHash,
                Role.USER,
                UserStatus.ACTIVE
        );
        User savedUser = userRepository.save(user);

        return new UserResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getRole(),
                savedUser.getStatus()
        );
    }
}
