package com.satya.admin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import de.codecentric.boot.admin.server.config.EnableAdminServer;

@SpringBootApplication
@EnableAdminServer
public class AdminSeverApplication {

	public static void main(String[] args) {
		SpringApplication.run(AdminSeverApplication.class, args);
	}

}
