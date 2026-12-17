package com.dinendra.springbootlearning.bootstrap;

import com.dinendra.springbootlearning.entity.AppUser;
import com.dinendra.springbootlearning.enums.UserRole;
import com.dinendra.springbootlearning.repository.AppUserRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Locale;

@Component
@ConditionalOnProperty(name = "app.bootstrap.admin.enabled", havingValue = "true")
public class AdminBootstrapRunner implements ApplicationRunner {
    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminBootstrapRunner(AppUserRepository appUserRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }
    @Value("${app.bootstrap.admin.email:}")
    private String adminEmail;
    @Value("${app.bootstrap.admin.password:}")
    private String adminPassword;

    @Override
    @Transactional
    public void run(ApplicationArguments args) throws Exception {
        if(adminEmail == null || adminEmail.isBlank() || adminPassword == null || adminPassword.isBlank()) {
            throw new IllegalStateException("Admin bootstrap credentials are required");
        }
        if(userRepository.count()>0) {
            throw new IllegalStateException("Admin Bootstrap is not allowed when users already exist");
        }

        AppUser user = new AppUser();
        user.setEmail(adminEmail.trim().toLowerCase(Locale.ROOT));
        user.setPassword(passwordEncoder.encode(adminPassword));
        user.setEnabled(true);
        user.setRole(UserRole.ADMIN);
        user.setCreated_at(Instant.now());

        userRepository.saveAndFlush(user);
    }
}
