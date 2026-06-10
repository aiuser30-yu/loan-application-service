package com.bank.loans.dto;

import java.math.BigDecimal;

/**
 * Data Transfer Object (DTO) for loan application requests.
 * Represents the JSON payload received from clients when applying for a loan.
 * This DTO is used to transfer data from the REST controller to the service layer.
 */
public class LoanApplicationRequest {
    /** Unique identifier for the loan applicant */
    private String applicantId;
    
    /** The amount of loan being requested */
    private BigDecimal requestedAmount;
    
    /** Applicant's credit score (used as primary decision factor) */
    private Integer creditScore;
    
    /** Applicant's annual income */
    private BigDecimal annualIncome;
    
    /** Current employment status of the applicant */
    private String employmentStatus;

    // Getters and Setters
    public String getApplicantId() { return applicantId; }
    public void setApplicantId(String applicantId) { this.applicantId = applicantId; }
    
    public BigDecimal getRequestedAmount() { return requestedAmount; }
    public void setRequestedAmount(BigDecimal requestedAmount) { this.requestedAmount = requestedAmount; }
    
    public Integer getCreditScore() { return creditScore; }
    public void setCreditScore(Integer creditScore) { this.creditScore = creditScore; }
    
    public BigDecimal getAnnualIncome() { return annualIncome; }
    public void setAnnualIncome(BigDecimal annualIncome) { this.annualIncome = annualIncome; }
    
    public String getEmploymentStatus() { return employmentStatus; }
    public void setEmploymentStatus(String employmentStatus) { this.employmentStatus = employmentStatus; }
}