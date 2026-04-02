package com.robowaves.shopperstack.admin.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

import com.robowaves.shopperstack.admin.dto.Admin;
public interface AdminRepository extends JpaRepository<Admin, Long> {

    Optional<Admin> findByAdminname(String adminname);
    
    Optional<Admin> findByEmail(String email);
    Optional<Admin> findByPhone(String phone);

    boolean existsByAdminname(String adminname);
}