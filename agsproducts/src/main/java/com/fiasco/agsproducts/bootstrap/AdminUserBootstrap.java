package com.fiasco.agsproducts.bootstrap;

import com.fiasco.agsproducts.dao.AdminUserRepository;
import com.fiasco.agsproducts.entity.AdminUser;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminUserBootstrap implements CommandLineRunner {
    private final AdminUserRepository adminUserRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminUserBootstrap(AdminUserRepository adminUserRepository, PasswordEncoder passwordEncoder) {
        this.adminUserRepository = adminUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if (adminUserRepository.findByUsername("agsgolfadmin").isEmpty()) {
            AdminUser agsAdmin = new AdminUser();
            agsAdmin.setUsername("agsgolfadmin");
            agsAdmin.setPassword(passwordEncoder.encode("naptown410"));
            agsAdmin.setRole("ADMIN");
            adminUserRepository.save(agsAdmin);
            System.out.println("Admin user created");
        }
    }
}
