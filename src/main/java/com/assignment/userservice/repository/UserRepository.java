package com.assignment.userservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.assignment.userservice.entity.User;

public interface UserRepository extends JpaRepository<User,String> {
	

}
