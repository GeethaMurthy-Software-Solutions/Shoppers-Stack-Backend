package com.robowaves.shopperstack;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class ShopperstackApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShopperstackApplication.class, args);
	}

}
