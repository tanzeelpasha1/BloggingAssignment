package com.blogging.one.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blogging.one.entities.User;

public interface UserRepo extends JpaRepository<User, Integer> { 

}
