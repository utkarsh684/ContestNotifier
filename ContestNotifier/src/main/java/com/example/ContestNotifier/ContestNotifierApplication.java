package com.example.ContestNotifier;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ContestNotifierApplication {

	public static void main(String[] args) {
		SpringApplication.run(ContestNotifierApplication.class, args);
	}

}
