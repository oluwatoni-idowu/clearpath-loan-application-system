package com.mis.loanweb.service;

import com.mis.loanweb.model.AppUser;
import com.mis.loanweb.model.LoanApplication;
import com.mis.loanweb.model.LoanStatus;
import com.mis.loanweb.repository.LoanApplicationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class LoanApplicationService {
    private final LoanApplicationRepository applications;

    public LoanApplicationService(LoanApplicationRepository applications) {
        this.applications = applications;
    }

    @Transactional
    public LoanApplication submit(AppUser customer, BigDecimal amount, BigDecimal monthlyIncome,
                                  String employmentStatus, Integer repaymentMonths, String purpose) {
        LoanApplication application = new LoanApplication();
        application.setApplicationNumber("LN-" + UUID.randomUUID().toString().replace("-", "").substring(0, 8).toUpperCase());
        application.setCustomer(customer);
        application.setAmount(amount);
        application.setMonthlyIncome(monthlyIncome);
        application.setEmploymentStatus(employmentStatus);
        application.setRepaymentMonths(repaymentMonths);
        application.setPurpose(purpose.trim());
        application.setStatus(LoanStatus.PENDING);
        return applications.save(application);
    }

    @Transactional(readOnly = true)
    public List<LoanApplication> customerApplications(Long customerId) {
        return applications.findByCustomer_IdOrderByCreatedAtDesc(customerId);
    }

    @Transactional(readOnly = true)
    public List<LoanApplication> allApplications() {
        return applications.findAllByOrderByCreatedAtDesc();
    }

    @Transactional(readOnly = true)
    public long customerCount(Long customerId) { return applications.countByCustomer_Id(customerId); }

    @Transactional(readOnly = true)
    public long customerStatusCount(Long customerId, LoanStatus status) {
        return applications.countByCustomer_IdAndStatus(customerId, status);
    }

    @Transactional(readOnly = true)
    public long statusCount(LoanStatus status) { return applications.countByStatus(status); }

    @Transactional(readOnly = true)
    public LoanApplication findById(Long id) {
        return applications.findById(id).orElseThrow(() -> new IllegalArgumentException("Loan application not found."));
    }

    @Transactional
    public void review(Long id, LoanStatus status, String note) {
        if (status == LoanStatus.PENDING) {
            throw new IllegalArgumentException("An officer cannot move an application back to PENDING.");
        }
        LoanApplication application = findById(id);
        application.setStatus(status);
        application.setOfficerNote(note == null || note.isBlank() ? null : note.trim());
        application.setReviewedAt(LocalDateTime.now());
        applications.save(application);
    }
}
