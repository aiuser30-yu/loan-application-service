package com.bank.loans.dto;

import java.math.BigDecimal;

/**
 * Data Transfer Object (DTO) for loan application decision responses.
 * Represents the JSON response sent back to the client after processing a loan application.
 * Contains the approval/rejection decision, interest rate, and a descriptive message.
 */
public class LoanDecisionResponse {
    /** The ID of the loan application record in the database (null if not yet persisted) */
    private Long applicationId;
    
    /** Status of the application decision: APPROVED or REJECTED */
    private String status;
    
    /** Interest rate assigned to the loan (null if application rejected) */
    private BigDecimal interestRate;
    
    /** Human-readable message explaining the decision */
    private String message;

    /**
     * Constructor to create a loan decision response.
     * 
     * @param applicationId the loan application ID (can be null for new applications)
     * @param status the decision status (APPROVED or REJECTED)
     * @param interestRate the interest rate if approved (null if rejected)
     * @param message a descriptive message explaining the decision
     */
    public LoanDecisionResponse(Long applicationId, String status,
                                BigDecimal interestRate, String message) {
        this.applicationId = applicationId;
        this.status = status;
        this.interestRate = interestRate;
        this.message = message;
    }

    // Getters
    public Long getApplicationId() { return applicationId; }
    public String getStatus() { return status; }
    public BigDecimal getInterestRate() { return interestRate; }
    public String getMessage() { return message; }
}