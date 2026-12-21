package com.DairyDash.Dairydash_AI;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import jakarta.persistence.Entity;

@SpringBootApplication //(scanBasePackages = "com.DairyDash")
//@EnableJpaRepositories(basePackages = "com.DairyDash")
//@EntityScan(basePackages = "com.DairyDash")
public class DairydashAiApplication {

	public static void main(String[] args) {
		SpringApplication.run(DairydashAiApplication.class, args);
	}

}
