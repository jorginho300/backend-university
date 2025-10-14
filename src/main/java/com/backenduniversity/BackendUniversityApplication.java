package com.backenduniversity;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;


@SpringBootApplication()
public class BackendUniversityApplication {
	

	public static void main(String[] args) {
		SpringApplication.run(BackendUniversityApplication.class, args);
	}

}
