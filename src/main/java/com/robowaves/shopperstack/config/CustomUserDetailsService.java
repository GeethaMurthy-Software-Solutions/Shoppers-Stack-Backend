package com.robowaves.shopperstack.config;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

import com.robowaves.shopperstack.admin.dao.AdminDao;
import com.robowaves.shopperstack.admin.dto.Admin;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private static final Logger logger = LoggerFactory.getLogger(CustomUserDetailsService.class);

    private final AdminDao adminDao;

    public CustomUserDetailsService(AdminDao adminDao) {
        this.adminDao = adminDao;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Admin admin = adminDao.findByAdminname(username)
                .orElseThrow(() -> {
                    logger.error("Admin not found: {}", username);
                    return new UsernameNotFoundException("Admin not found");
                });

        logger.info("Admin loaded successfully: {}", username);

        return User.builder()
                .username(admin.getAdminname())
                .password(admin.getPassword())
                .authorities(
                        List.of(new SimpleGrantedAuthority("ROLE_" + admin.getRole().name()))
                )
                .build();
    }
}