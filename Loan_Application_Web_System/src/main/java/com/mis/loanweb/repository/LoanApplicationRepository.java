package com.mis.loanweb.repository;

import com.mis.loanweb.model.LoanApplication;
import com.mis.loanweb.model.LoanStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LoanApplicationRepository extends JpaRepository<LoanApplication, Long> {
    List<LoanApplication> findByCustomer_IdOrderByCreatedAtDesc(Long customerId);
    List<LoanApplication> findAllByOrderByCreatedAtDesc();
    long countByCustomer_Id(Long customerId);
    long countByCustomer_IdAndStatus(Long customerId, LoanStatus status);
    long countByStatus(LoanStatus status);
}
