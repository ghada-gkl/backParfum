package com.example.demo.config;

import com.example.demo.domain.AppUser;
import com.example.demo.domain.UserRole;
import com.example.demo.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    
    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Check if admin user exists
        var existingAdmin = appUserRepository.findByUsername("admin");
        
        if (existingAdmin.isEmpty()) {
            log.info("Creating default admin user...");
            
            AppUser admin = new AppUser();
            admin.setUsername("admin");
            admin.setEmail("admin@perfume.com");
            admin.setPasswordHash(passwordEncoder.encode("admin123"));
            admin.setRole(UserRole.ADMIN);
            admin.setFullName("Administrator");
            admin.setCreatedAt(Instant.now());
            
            appUserRepository.save(admin);
            log.info("Default admin user created successfully!");
            log.info("Login with username: admin, password: admin123");
        } else {
            // Update existing admin user's password to ensure it's correct
            AppUser admin = existingAdmin.get();
            String newPasswordHash = passwordEncoder.encode("admin123");
            
            // Only update if password is different
            if (!admin.getPasswordHash().equals(newPasswordHash)) {
                admin.setPasswordHash(newPasswordHash);
                admin.setRole(UserRole.ADMIN); // Ensure role is ADMIN
                appUserRepository.save(admin);
                log.info("Admin user password updated to: admin123");
            } else {
                log.info("Admin user already exists with correct password");
            }
        }
    }
}
