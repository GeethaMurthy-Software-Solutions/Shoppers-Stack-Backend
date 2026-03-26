package com.robowaves.shopperstack.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.robowaves.shopperstack.dao.AdminDao;

@Service
public class AdminService {
	@Autowired
	private AdminDao adminDao;
	
}
