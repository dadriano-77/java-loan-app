package com.java.hris.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.java.hris.model.User;

public interface EmployeeRepository extends JpaRepository<User, Long> {
    Optional<User> findByUserId(String userId);
}
