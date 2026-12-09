package com.mis.loanweb.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping("/")
    public String home(HttpSession session) {
        Object role = session.getAttribute("userRole");
        if ("CUSTOMER".equals(role)) return "redirect:/customer/dashboard";
        if ("OFFICER".equals(role)) return "redirect:/officer/dashboard";
        return "index";
    }
}
