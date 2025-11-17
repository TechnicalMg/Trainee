package com.restcontroller.creatingAPIs.repository;

import com.restcontroller.creatingAPIs.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<Users, Long> {
    boolean existsByEmail(String email);
    Users findByEmail(String email);
}
