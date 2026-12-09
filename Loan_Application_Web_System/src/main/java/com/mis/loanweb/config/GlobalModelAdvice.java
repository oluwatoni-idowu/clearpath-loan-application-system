package com.mis.loanweb.config;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalModelAdvice {
    @ModelAttribute("signedInName")
    public String signedInName(HttpSession session) {
        Object name = session.getAttribute("userName");
        return name == null ? null : name.toString();
    }

    @ModelAttribute("signedInRole")
    public String signedInRole(HttpSession session) {
        Object role = session.getAttribute("userRole");
        return role == null ? null : role.toString();
    }
}
