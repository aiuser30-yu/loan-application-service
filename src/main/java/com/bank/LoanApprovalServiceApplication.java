package com.bank;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot application entry point for the Loan Approval Service.
 * Initializes and starts the loan approval microservice that processes loan applications
 * through REST endpoints and applies credit score-based approval logic.
 */
@SpringBootApplication
public class LoanApprovalServiceApplication {

	/**
	 * Main method to bootstrap the Spring Boot application.
	 * 
	 * @param args command-line arguments
	 */
	public static void main(String[] args) {
		SpringApplication.run(LoanApprovalServiceApplication.class, args);
	}

}
