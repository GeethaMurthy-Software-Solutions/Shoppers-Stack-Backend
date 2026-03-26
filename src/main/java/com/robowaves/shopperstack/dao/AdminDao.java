package com.robowaves.shopperstack.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.robowaves.shopperstack.dto.Admin;
import com.robowaves.shopperstack.repository.AdminRepository;

@Repository
public class AdminDao {
	@Autowired
	private AdminRepository adminRepository;
	
	public Admin getAdmin() {
		return null;
	}
}
