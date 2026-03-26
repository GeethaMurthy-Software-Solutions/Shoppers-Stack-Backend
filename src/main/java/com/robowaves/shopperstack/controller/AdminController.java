package com.robowaves.shopperstack.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.robowaves.shopperstack.service.AdminService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/")
public class AdminController {
	@Autowired
	private AdminService adminService;

	@GetMapping("/")
	public String login() {
		return "WElcome Admin".toUpperCase();
	}

}
