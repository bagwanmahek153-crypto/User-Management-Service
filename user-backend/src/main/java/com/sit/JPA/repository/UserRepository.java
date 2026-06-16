package com.sit.JPA.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sit.JPA.model.User;

public interface UserRepository extends JpaRepository<User,Long>{

}
