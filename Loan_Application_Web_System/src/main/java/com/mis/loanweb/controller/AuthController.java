
package com.mis.loanweb.controller;

import com.mis.loanweb.form.LoginForm;
import com.mis.loanweb.form.RegisterForm;
import com.mis.loanweb.model.AppUser;
import com.mis.loanweb.model.UserRole;
import com.mis.loanweb.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final UserService users;

    public AuthController(UserService users) {
        this.users = users;
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        if (!model.containsAttribute("registerForm")) {
            model.addAttribute("registerForm", new RegisterForm());
        }
        return "register";
    }

    @PostMapping("/register")
    public String register(
            @Valid @ModelAttribute RegisterForm registerForm,
            BindingResult result,
            Model model) {

        if (!registerForm.getPassword().equals(registerForm.getConfirmPassword())) {
            result.rejectValue(
                    "confirmPassword",
                    "password.mismatch",
                    "The passwords do not match."
            );
        }

        if (result.hasErrors()) {
            return "register";
        }

        try {
            AppUser user = users.registerCustomer(
                    registerForm.getFullName(),
                    registerForm.getEmail(),
                    registerForm.getPhone(),
                    registerForm.getPassword()
            );

            model.addAttribute(
                    "successMessage",
                    "Your account has been created. You can now sign in."
            );

            model.addAttribute("loginForm", new LoginForm());

            return "login";

        } catch (IllegalArgumentException ex) {
            model.addAttribute("pageError", ex.getMessage());
            return "register";
        }
    }

    @GetMapping("/login")
    public String loginPage(Model model, HttpSession session) {

        if (session.getAttribute("userId") != null) {
            return "CUSTOMER".equals(session.getAttribute("userRole"))
                    ? "redirect:/customer/dashboard"
                    : "redirect:/officer/dashboard";
        }

        if (!model.containsAttribute("loginForm")) {
            model.addAttribute("loginForm", new LoginForm());
        }

        return "login";
    }

    @PostMapping("/login")
    public String login(
            @Valid @ModelAttribute LoginForm loginForm,
            BindingResult result,
            HttpServletRequest request,
            Model model) {

        if (result.hasErrors()) {
            return "login";
        }

        return users.authenticate(
                loginForm.getEmail(),
                loginForm.getPassword()
        ).map(user -> {

            HttpSession oldSession = request.getSession(false);

            if (oldSession != null) {
                oldSession.invalidate();
            }

            HttpSession session = request.getSession(true);

            session.setAttribute("userId", user.getId());
            session.setAttribute("userName", user.getFullName());
            session.setAttribute("userRole", user.getRole().name());

            return user.getRole() == UserRole.OFFICER
                    ? "redirect:/officer/dashboard"
                    : "redirect:/customer/dashboard";

        }).orElseGet(() -> {

            model.addAttribute(
                    "pageError",
                    "The email address or password is incorrect."
            );

            return "login";
        });
    }

    @GetMapping("/logout")
    public String logout(
            HttpServletRequest request,
            HttpServletResponse response) {

        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate();
        }

        response.setHeader(
                "Cache-Control",
                "no-cache, no-store, must-revalidate"
        );

        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);

        return "redirect:/?loggedOut=true";
    }
}
