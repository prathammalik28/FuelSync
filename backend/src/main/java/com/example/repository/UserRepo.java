package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entites.User;

public interface UserRepo extends JpaRepository<User, Long> {

}
