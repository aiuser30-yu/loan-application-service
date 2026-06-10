package com.bank.loans.repository;

import com.bank.loans.domain.LoanApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Spring Data JPA Repository for LoanApplication entity.
 * Provides database access methods for CRUD operations and custom queries on loan applications.
 * Extends JpaRepository to inherit standard CRUD operations (save, findById, delete, etc.).
 */
@Repository
public interface LoanApplicationRepository extends JpaRepository<LoanApplication, Long> {
    /**
     * Retrieves all loan applications for a specific applicant.
     * 
     * @param applicantId the applicant's unique identifier
     * @return list of LoanApplication records matching the applicantId
     */
    List<LoanApplication> findByApplicantId(String applicantId);
    
    /**
     * Retrieves all loan applications with a specific status.
     * 
     * @param status the application status (APPROVED, REJECTED, PENDING, etc.)
     * @return list of LoanApplication records matching the status
     */
    List<LoanApplication> findByStatus(String status);
}