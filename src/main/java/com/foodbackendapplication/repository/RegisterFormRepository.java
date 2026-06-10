package com.foodbackendapplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.foodbackendapplication.entity.RegisterForm;

@Repository
public interface RegisterFormRepository
extends JpaRepository<RegisterForm, Long> {

RegisterForm findByEmailAndPassword(
    String email,
    String password);
}
