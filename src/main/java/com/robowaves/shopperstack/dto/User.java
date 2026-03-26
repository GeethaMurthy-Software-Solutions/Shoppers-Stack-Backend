package com.robowaves.shopperstack.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


@Entity
@Table(name = "shopperStackuser")
@Data
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	private String firtName;
	private String lastName;
	private String email;
	private String contact;
	private String password;
	private String gender;
	private String country;
	private String state;
}
