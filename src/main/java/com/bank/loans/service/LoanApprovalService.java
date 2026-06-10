package com.bank.loans.service;

import com.bank.loans.domain.LoanApplication;
import com.bank.loans.dto.LoanApplicationRequest;
import com.bank.loans.dto.LoanDecisionResponse;
import com.bank.loans.repository.LoanApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Service layer for loan approval processing.
 * Implements the core business logic for evaluating loan applications based on credit score.
 *
 * Credit Score Decision Rules:
 * - < 300: REJECTED (insufficient credit)
 * - 300-599: REJECTED (below minimum threshold)
 * - 600-749: APPROVED (standard rate: 12.0%)
 * - >= 750: APPROVED (excellent rate: 7.5%)
 */
@Service
public class LoanApprovalService {

    @Autowired
    private LoanApplicationRepository loanApplicationRepository;

    /**
     * Processes a loan application request and returns an approval decision.
     *
     * @param request the loan application request with applicant details
     * @return LoanDecisionResponse containing approval status, interest rate, and decision message
     */
    public LoanDecisionResponse processApplication(LoanApplicationRequest request) {
        System.out.println("Processing loan for: " + request.getApplicantId());

        LoanApplication application = new LoanApplication();

        String status;
        BigDecimal rate;
        String message;

        // Credit score validation and tier-based decision logic
        if (request.getCreditScore() == null || request.getCreditScore() < 300) {
            // Tier 1: No credit score or insufficient credit - REJECT
            status = "REJECTED";
            rate = null;
            message = "Credit score too low or not provided";
        } else if (request.getCreditScore() >= 750) {
            // Tier 4: Excellent credit (750+) - APPROVE with best rate (7.5%)
            status = "APPROVED";
            rate = new BigDecimal("7.5");
            message = "Excellent credit profile";
        } else if (request.getCreditScore() >= 600) {
            // Tier 3: Good credit (600-749) - APPROVE with standard rate (12.0%)
            status = "APPROVED";
            rate = new BigDecimal("12.0");
            message = "Standard credit profile";
        } else {
            // Tier 2: Poor credit (300-599) - REJECT
            status = "REJECTED";
            rate = null;
            message = "Credit score below minimum threshold";
        }

        return new LoanDecisionResponse(null, status, rate, message);
    }
}