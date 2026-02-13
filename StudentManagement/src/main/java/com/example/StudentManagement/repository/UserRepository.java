package com.example.StudentManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.StudentManagement.model.UserModel;

public interface UserRepository extends JpaRepository<UserModel, Integer> {

}
