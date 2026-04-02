package com.robowaves.shopperstack.admin.dao;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.robowaves.shopperstack.admin.dto.Admin;
import com.robowaves.shopperstack.admin.repository.AdminRepository;

@Repository
public class AdminDao {

    private static final Logger logger = LoggerFactory.getLogger(AdminDao.class);

    private final AdminRepository repository;

    public AdminDao(AdminRepository repository) {
        this.repository = repository;
    }

    // 🔍 Find by adminname
    public Optional<Admin> findByAdminname(String adminname) {
        if (adminname == null || adminname.isBlank()) {
            throw new IllegalArgumentException("Adminname cannot be null or blank");
        }
        logger.info("Fetching admin by adminname: {}", adminname);
        return repository.findByAdminname(adminname);
    }

    // 🔍 Find by ID
    public Optional<Admin> findById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }
        logger.info("Fetching admin by ID: {}", id);
        return repository.findById(id);
    }

    // 🔍 Find by Email
    public Optional<Admin> findByEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be null or blank");
        }
        logger.info("Fetching admin by email: {}", email);
        return repository.findByEmail(email);
    }

    // 🔍 Find by Phone
    public Optional<Admin> findByPhone(String phone) {
        if (phone == null || phone.isBlank()) {
            throw new IllegalArgumentException("Phone cannot be null or blank");
        }
        logger.info("Fetching admin by phone: {}", phone);
        return repository.findByPhone(phone);
    }

    // ✅ Exists check (optimized)
    public boolean existsByAdminname(String adminname) {
        if (adminname == null || adminname.isBlank()) {
            throw new IllegalArgumentException("Adminname cannot be null or blank");
        }
        return repository.existsByAdminname(adminname);
    }

    // 💾 Save / Update
    public Admin save(Admin admin) {
        if (admin == null) {
            throw new IllegalArgumentException("Admin cannot be null");
        }
        logger.info("Saving admin: {}", admin.getAdminname());
        return repository.save(admin);
    }

    // ❌ Delete
    public void deleteById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }
        logger.warn("Deleting admin with ID: {}", id);
        repository.deleteById(id);
    }
}