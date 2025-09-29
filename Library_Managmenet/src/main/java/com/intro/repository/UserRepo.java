package com.intro.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.intro.Entity.User;

public interface UserRepo extends JpaRepository<User, String> {

}
