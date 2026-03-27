package com.CRUD.respsitory;

import org.springframework.data.jpa.repository.JpaRepository;

import com.CRUD.models.User;

public interface UserRepository extends JpaRepository<User, Long> {}