package com.example.swaggerDemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.swaggerDemo.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
