package com.fiasco.agsproducts.controller;

import com.fiasco.agsproducts.entity.AdminUser;
import com.fiasco.agsproducts.service.AdminService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Validated
@RestController
@RequestMapping("api/admin")
public class AdminController {
    private final AdminService adminService;
    private static final Logger logger = LoggerFactory.getLogger(AdminController.class);

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping
    public ResponseEntity<List<AdminUser>> getAllAdmins() {
        try {
            logger.info("GET: /api/admin");

            List<AdminUser> admins = adminService.findAllAdmins();

            if (admins.isEmpty()) {
                logger.warn("GET: /api/admin - no admins found");
                return ResponseEntity.noContent().build();
            }

            logger.info("GET: /api/admin - Return {} Admin Users", admins.size());
            return ResponseEntity.ok(admins);
        } catch (Exception e) {
            logger.error("GET /api/admin - Error fetching all admins: ", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<Object> addAdmin(@Valid @RequestBody AdminUser adminUser) {
        try {
            AdminUser newAdmin = adminService.saveAdmin(adminUser);
            logger.info("POST /api/admin - New Admin User created: {}", newAdmin.getUsername());
            return ResponseEntity.status(HttpStatus.CREATED).body(newAdmin);
        } catch (Exception e) {
            logger.error("POST /api/admin - Error creating new admin: ", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An error occured while creating the new admin");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAdmin(@Valid @PathVariable Long id) {
        try {
            Optional<AdminUser> adminUser = adminService.findAdminById(id);

            if (adminUser.isPresent()) {
                logger.info("DELETE /api/admin/{} - Admin User found", id);
                adminService.deleteAdminById(id);

                logger.info("DELETE /api/admin/{} - Admin User deleted", id);
                return ResponseEntity.ok("Admin User deleted successfully");
            } else {
                logger.warn("DELETE /api/admin/{} - Admin User NOT found", id);
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            logger.error("DELETE api/admin/{} - Error deleting Admin User: ", id, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An error occured while deleting the Admin User");

        }
    }
}
