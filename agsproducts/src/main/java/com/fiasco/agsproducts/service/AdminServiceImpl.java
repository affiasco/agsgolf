package com.fiasco.agsproducts.service;

import com.fiasco.agsproducts.dao.AdminUserRepository;
import com.fiasco.agsproducts.entity.AdminUser;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AdminServiceImpl implements AdminService {
    private static final Logger logger = LoggerFactory.getLogger(AdminServiceImpl.class);
    private final AdminUserRepository adminUserRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminServiceImpl(AdminUserRepository adminUserRepository, PasswordEncoder passwordEncoder) {
        this.adminUserRepository = adminUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<AdminUser> findAllAdmins() {
        logger.info("Fetchign all Admin Users");
        return adminUserRepository.findAll();
    }

    public Optional<AdminUser> findAdminById(Long id) {
        logger.info("Fetching Admin User with ID: {}", id);
        return adminUserRepository.findById(id);
    }

    @Override
    public AdminUser saveAdmin(AdminUser admin) {
        admin.setRole("ADMIN");
        admin.setPassword(passwordEncoder.encode(admin.getPassword()));
        logger.info("Adding Admin User: {}", admin);
        return adminUserRepository.save(admin);
    }

    @Override
    public void deleteAdminById(Long id) {
        if (adminUserRepository.existsById(id)) {
            logger.info("Deleting Admin User by ID: {}", id);
            adminUserRepository.deleteById(id);
        } else {
            logger.warn("Attempted to delete Admin User with ID: {} but it was not found", id);
        }
    }

}
