package com.fiasco.agsproducts.service;

import com.fiasco.agsproducts.entity.AdminUser;

import java.util.List;
import java.util.Optional;

public interface AdminService {
    public List<AdminUser> findAllAdmins();

    public AdminUser saveAdmin(AdminUser admin);

    public void deleteAdminById(Long id);

    public Optional<AdminUser> findAdminById(Long id);
}
