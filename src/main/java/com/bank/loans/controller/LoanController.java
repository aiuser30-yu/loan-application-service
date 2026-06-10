package com.bank.loans.controller;

import com.bank.loans.dto.LoanApplicationRequest;
import com.bank.loans.dto.LoanDecisionResponse;
import com.bank.loans.service.LoanApprovalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for loan application endpoints.
 * Handles incoming loan application requests and delegates processing to the LoanApprovalService.
 */
@RestController
@RequestMapping("/api/loans")
public class LoanController {

    @Autowired
    private LoanApprovalService loanApprovalService;

    /**
     * Endpoint to submit a new loan application.
     *
     * @param request the loan application request containing applicant details and loan amount
     * @return ResponseEntity containing the loan decision response with approval status and interest rate
     *
     * POST /api/loans/apply
     */
    @PostMapping("/apply")
    public ResponseEntity<LoanDecisionResponse> applyForLoan(
            @RequestBody LoanApplicationRequest request) {
        LoanDecisionResponse response = loanApprovalService.processApplication(request);
        return ResponseEntity.ok(response);
    }
}