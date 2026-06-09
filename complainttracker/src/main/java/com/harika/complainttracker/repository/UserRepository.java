package com.harika.complainttracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.harika.complainttracker.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);

}