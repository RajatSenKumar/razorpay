package com.razorpayment;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class RazorpayappApplication {

	private static final Logger logger = LoggerFactory.getLogger(RazorpayappApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(RazorpayappApplication.class, args);
		logger.info("RazorpayApp Application started successfully.");
	}
}