
package com.mis.loanweb.controller;

import com.mis.loanweb.model.LoanStatus;
import com.mis.loanweb.service.LoanApplicationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class OfficerController {

    private final LoanApplicationService applications;

    public OfficerController(LoanApplicationService applications) {
        this.applications = applications;
    }

    @GetMapping("/officer/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("applications", applications.allApplications());
        model.addAttribute("totalCount", applications.allApplications().size());
        model.addAttribute("pendingCount", applications.statusCount(LoanStatus.PENDING));
        model.addAttribute("reviewCount", applications.statusCount(LoanStatus.UNDER_REVIEW));
        model.addAttribute("approvedCount", applications.statusCount(LoanStatus.APPROVED));
        model.addAttribute("rejectedCount", applications.statusCount(LoanStatus.REJECTED));

        return "officer-dashboard";
    }

    @GetMapping("/officer/applications/{id}")
    public String detail(@PathVariable Long id, Model model) {

        var loanApplication = applications.findById(id);

        System.out.println("DEBUG - Application ID: " + loanApplication.getId());
        System.out.println("DEBUG - Application Status: " + loanApplication.getStatus());

        model.addAttribute("loanApplication", loanApplication);
        model.addAttribute("statuses", LoanStatus.values());

        return "officer-detail";
    }

    @PostMapping("/officer/applications/{id}/review")
    public String review(
            @PathVariable Long id,
            @RequestParam String status,
            @RequestParam(required = false) String note,
            RedirectAttributes redirectAttributes) {

        try {
            LoanStatus newStatus = LoanStatus.valueOf(status);

            applications.review(id, newStatus, note);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "The application status has been updated."
            );

        } catch (IllegalArgumentException ex) {

            redirectAttributes.addFlashAttribute(
                    "pageError",
                    "Please choose a valid application status."
            );
        }

        return "redirect:/officer/applications/" + id;
    }
}
