package com.ganpati.shedLock_example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class ShedLockExampleApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShedLockExampleApplication.class, args);
	}

}
