package com.modus.JoyCare;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class JoyCareApplication {

	public static void main(String[] args) {
		SpringApplication.run(JoyCareApplication.class, args);
	}

}
