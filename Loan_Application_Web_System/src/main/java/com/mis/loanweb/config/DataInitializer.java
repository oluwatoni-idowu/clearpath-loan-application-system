package com.mis.loanweb.config;

import com.mis.loanweb.service.UserService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner seedDemoOfficer(
            UserService users,
            @Value("${app.demo-officer.enabled:true}") boolean enabled,
            @Value("${app.demo-officer.name:Demo Loan Officer}") String name,
            @Value("${app.demo-officer.email:officer@loanapp.local}") String email,
            @Value("${app.demo-officer.password:OfficerDemo2026!}") String password) {
        return args -> {
            if (enabled) users.createDemoOfficerIfMissing(name, email, password);
        };
    }
}
