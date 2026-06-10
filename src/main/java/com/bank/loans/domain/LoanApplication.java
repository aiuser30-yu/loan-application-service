package com.bank.loans.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * JPA Entity representing a loan application record in the database.
 * Maps to the 'loan_applications' table and stores all application details including
 * applicant info, loan request amount, credit assessment, and approval decision.
 */
@Entity
@Table(name = "loan_applications")
public class LoanApplication {

    /** Primary key: auto-generated unique identifier */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Unique identifier for the loan applicant */
    private String applicantId;
    
    /** The amount of loan requested by the applicant */
    private BigDecimal requestedAmount;
    
    /** Applicant's credit score (typically 300-850) */
    private Integer creditScore;
    
    /** Applicant's annual income in currency units */
    private BigDecimal annualIncome;
    
    /** Employment status of the applicant (e.g., EMPLOYED, SELF_EMPLOYED, UNEMPLOYED) */
    private String employmentStatus;
    
    /** Current status of the application (APPROVED, REJECTED, PENDING) */
    private String status;
    
    /** Interest rate assigned to the approved loan (null if rejected) */
    private BigDecimal interestRate;
    
    /** Timestamp when the application was created */
    private LocalDateTime createdAt;
    
    /** Reason for rejection (null if approved) */
    private String rejectionReason;
    
    // No-args constructor required by JPA
    /**
     * Default no-argument constructor for JPA entity instantiation.
     */
    public LoanApplication() {

    }
}