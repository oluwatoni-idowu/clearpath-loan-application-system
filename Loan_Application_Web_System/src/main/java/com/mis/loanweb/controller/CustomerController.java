package com.mis.loanweb.controller;

import com.mis.loanweb.form.LoanForm;
import com.mis.loanweb.model.AppUser;
import com.mis.loanweb.model.LoanStatus;
import com.mis.loanweb.repository.UserRepository;
import com.mis.loanweb.service.LoanApplicationService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CustomerController {
    private final UserRepository users;
    private final LoanApplicationService applications;

    public CustomerController(UserRepository users, LoanApplicationService applications) {
        this.users = users;
        this.applications = applications;
    }

    private AppUser currentUser(HttpSession session) {
        Long id = (Long) session.getAttribute("userId");
        return users.findById(id).orElseThrow(() -> new IllegalStateException("Signed-in customer account was not found."));
    }

    @GetMapping("/customer/dashboard")
    public String dashboard(HttpSession session, Model model) {
        AppUser customer = currentUser(session);
        model.addAttribute("customer", customer);
        model.addAttribute("recentApplications", applications.customerApplications(customer.getId()).stream().limit(5).toList());
        model.addAttribute("totalApplications", applications.customerCount(customer.getId()));
        model.addAttribute("pendingCount", applications.customerStatusCount(customer.getId(), LoanStatus.PENDING));
        model.addAttribute("approvedCount", applications.customerStatusCount(customer.getId(), LoanStatus.APPROVED));
        return "customer-dashboard";
    }

    @GetMapping("/customer/apply")
    public String applyPage(Model model) {
        model.addAttribute("loanForm", new LoanForm());
        return "apply";
    }

    @PostMapping("/customer/apply")
    public String apply(@Valid @ModelAttribute LoanForm loanForm, BindingResult result,
                        HttpSession session, Model model) {
        if (result.hasErrors()) return "apply";
        AppUser customer = currentUser(session);
        var saved = applications.submit(customer, loanForm.getAmount(), loanForm.getMonthlyIncome(),
                loanForm.getEmploymentStatus(), loanForm.getRepaymentMonths(), loanForm.getPurpose());
        model.addAttribute("submittedApplication", saved);
        return "application-submitted";
    }

    @GetMapping("/customer/applications")
    public String myApplications(HttpSession session, Model model) {
        AppUser customer = currentUser(session);
        model.addAttribute("applications", applications.customerApplications(customer.getId()));
        return "customer-applications";
    }
}
