package com.cg.repo;

import com.cg.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LoanRepository extends JpaRepository<Loan, Long> {

    // Find loans by applicant name with a specific status
    List<Loan> findByApplicantNameAndStatus(String applicantName, String status);
}