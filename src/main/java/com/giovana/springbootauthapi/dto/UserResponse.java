package com.giovana.springbootauthapi.dto;

import com.giovana.springbootauthapi.enums.Role;
import com.giovana.springbootauthapi.enums.UserStatus;

import java.util.UUID;

public class UserResponse {
    private UUID id;
    private String name;
    private String email;
    private Role role;
    private UserStatus status;

    public UserResponse(UUID id, String name, String email, Role role, UserStatus status){
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
        this.status = status;
    }

    public UUID getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }

    public Role getRole(){
        return role;
    }

    public UserStatus getStatus(){
        return status;
    }
}
