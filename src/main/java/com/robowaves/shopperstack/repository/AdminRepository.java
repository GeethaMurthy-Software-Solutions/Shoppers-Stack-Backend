package com.robowaves.shopperstack.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.robowaves.shopperstack.dto.Admin;

public interface AdminRepository extends JpaRepository<Admin, Integer>{
	
}
