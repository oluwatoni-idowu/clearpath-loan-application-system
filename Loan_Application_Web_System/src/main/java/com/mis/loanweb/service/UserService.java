package com.mis.loanweb.service;

import com.mis.loanweb.model.AppUser;
import com.mis.loanweb.model.UserRole;
import com.mis.loanweb.repository.UserRepository;
import com.mis.loanweb.util.PasswordUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository users;
    private final PasswordUtil passwords;

    public UserService(UserRepository users, PasswordUtil passwords) {
        this.users = users;
        this.passwords = passwords;
    }

    @Transactional
    public AppUser registerCustomer(String fullName, String email, String phone, String password) {
        String normalEmail = email.trim().toLowerCase();
        if (users.existsByEmailIgnoreCase(normalEmail)) {
            throw new IllegalArgumentException("An account with that email address already exists.");
        }
        AppUser user = new AppUser();
        user.setFullName(fullName.trim());
        user.setEmail(normalEmail);
        user.setPhone(phone == null ? "" : phone.trim());
        user.setPasswordHash(passwords.hash(password));
        user.setRole(UserRole.CUSTOMER);
        return users.save(user);
    }

    @Transactional(readOnly = true)
    public Optional<AppUser> authenticate(String email, String password) {
        return users.findByEmailIgnoreCase(email.trim())
                .filter(user -> passwords.matches(password, user.getPasswordHash()));
    }

    @Transactional
    public void createDemoOfficerIfMissing(String name, String email, String password) {
        if (users.existsByEmailIgnoreCase(email)) return;
        AppUser officer = new AppUser();
        officer.setFullName(name);
        officer.setEmail(email);
        officer.setPhone("");
        officer.setPasswordHash(passwords.hash(password));
        officer.setRole(UserRole.OFFICER);
        users.save(officer);
    }
}
