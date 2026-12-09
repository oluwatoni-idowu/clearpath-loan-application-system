package com.mis.loanweb.web;

import com.mis.loanweb.model.UserRole;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class RoleAccessInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String path = request.getRequestURI();
        boolean customerArea = path.startsWith("/customer/");
        boolean officerArea = path.startsWith("/officer/");
        if (!customerArea && !officerArea) return true;

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("/login?required=true");
            return false;
        }

        String role = String.valueOf(session.getAttribute("userRole"));
        if (customerArea && !UserRole.CUSTOMER.name().equals(role)) {
            response.sendRedirect("/officer/dashboard");
            return false;
        }
        if (officerArea && !UserRole.OFFICER.name().equals(role)) {
            response.sendRedirect("/customer/dashboard");
            return false;
        }
        return true;
    }
}
