package com.giovana.springbootauthapi.repository;

import com.giovana.springbootauthapi.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
}
