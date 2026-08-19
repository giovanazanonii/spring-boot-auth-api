package com.giovana.springbootauthapi.entity;

import com.giovana.springbootauthapi.enums.Role;
import com.giovana.springbootauthapi.enums.UserStatus;
import jakarta.persistence.*;
import jakarta.persistence.Table;
import java.util.UUID;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserStatus status;

    public User(){

    }

    public User(String name, String email, String password, Role role, UserStatus status){
        this.name = name;
        this.email = email;
        this.password = password;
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
        return  email;
    }

    public String getPassword(){
        return password;
    }

    public Role getRole(){
        return role;
    }

    public UserStatus getStatus(){
        return status;
    }
}