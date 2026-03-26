package com.robowaves.shopperstack.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.robowaves.shopperstack.dto.User;

public interface UserRepository extends JpaRepository<User, Integer>{
	
}
