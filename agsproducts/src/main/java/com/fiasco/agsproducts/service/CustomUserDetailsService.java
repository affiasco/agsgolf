package com.fiasco.agsproducts.service;

import com.fiasco.agsproducts.dao.AdminUserRepository;
import com.fiasco.agsproducts.entity.AdminUser;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final AdminUserRepository adminUserRepository;
    private final PasswordEncoder passwordEncoder;

    public CustomUserDetailsService(AdminUserRepository repository, PasswordEncoder passwordEncoder) {
        this.adminUserRepository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AdminUser user = adminUserRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return User.builder()
                .username((user.getUsername()))
                .password(user.getPassword())
                .roles(user.getRole())
                .build();
    }

    public AdminUser saveAdmin(AdminUser user) {
        return adminUserRepository.save(user);
    }
}
