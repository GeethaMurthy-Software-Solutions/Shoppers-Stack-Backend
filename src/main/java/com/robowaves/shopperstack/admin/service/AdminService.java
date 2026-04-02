package com.robowaves.shopperstack.admin.service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.robowaves.shopperstack.admin.dao.AdminDao;
import com.robowaves.shopperstack.admin.dto.Admin;
import com.robowaves.shopperstack.admin.dto.AdminLoginRequest;
import com.robowaves.shopperstack.admin.dto.AdminUpdateRequest;
import com.robowaves.shopperstack.config.JwtUtil;
import com.robowaves.shopperstack.exceptions.CreadentialsAreMissingException;
import com.robowaves.shopperstack.exceptions.DuplicateResourceException;
import com.robowaves.shopperstack.exceptions.InvalidCredentialsException;

@Service
public class AdminService {

    private static final Logger logger = LoggerFactory.getLogger(AdminService.class);

    private final AdminDao adminDao;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    public AdminService(AdminDao adminDao, PasswordEncoder passwordEncoder, JwtUtil jwtUtil,
            AuthenticationManager authenticationManager) {
        this.adminDao = adminDao;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.authenticationManager = authenticationManager;
    }

    //  REGISTER (no change)
    public void register(Admin admin) {
        logger.info("Registering new admin: {}", admin.getAdminname());

        if (admin.getAdminname() == null || admin.getAdminname().isBlank() ||
            admin.getEmail() == null || admin.getEmail().isBlank() ||
            admin.getPhone() == null || admin.getPhone().isBlank() ||
            admin.getRole() == null ||
            admin.getPassword() == null || admin.getPassword().isBlank()) {

            throw new CreadentialsAreMissingException("Credentials are missing");
        }

        Optional<Admin> existingAdminName = adminDao.findByAdminname(admin.getAdminname());
        if (existingAdminName.isPresent()) {
            throw new DuplicateResourceException("Admin already exists with this username");
        }

        Optional<Admin> existingEMail = adminDao.findByEmail(admin.getEmail());
        if (existingEMail.isPresent()) {
            throw new DuplicateResourceException("Admin already exists with this Email");
        }

        Optional<Admin> existingContact = adminDao.findByPhone(admin.getPhone());
        if (existingContact.isPresent()) {
            throw new DuplicateResourceException("Admin already exists with this Contact Number");
        }

        admin.setPassword(passwordEncoder.encode(admin.getPassword()));
        adminDao.save(admin);
    }

    //  LOGIN (UPDATED)
    public Map<String, String> login(AdminLoginRequest request) {

        logger.info("Login attempt for: {}", request.getAdminname());

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getAdminname(),
                            request.getPassword()
                    )
            );
        } catch (Exception e) {
            logger.error("Invalid login attempt for: {}", request.getAdminname());
            throw new InvalidCredentialsException("Invalid username or password");
        }

        //  Fetch admin
        Admin admin = adminDao.findByAdminname(request.getAdminname())
                .orElseThrow(() -> new InvalidCredentialsException("Admin not found"));

        //  Generate tokens
        String accessToken = jwtUtil.generateAccessToken(admin.getAdminname());
        String refreshToken = jwtUtil.generateRefreshToken(admin.getAdminname());

        //  Return both tokens
        Map<String, String> tokens = new HashMap<>();
        tokens.put("accessToken", accessToken);
        tokens.put("refreshToken", refreshToken);

        return tokens;
    }

    // REFRESH TOKEN (NEW)
    public String refreshAccessToken(String refreshToken) {

        logger.info("Refreshing access token");

        //  Check if refresh token is valid type
        if (!jwtUtil.isRefreshToken(refreshToken)) {
            throw new InvalidCredentialsException("Invalid refresh token");
        }

        //  Extract username
        String username = jwtUtil.extractUsername(refreshToken);

        // 🔍 Validate token
        if (!jwtUtil.validateToken(refreshToken, username)) {
            throw new InvalidCredentialsException("Refresh token expired or invalid");
        }

        //  Generate new access token
        return jwtUtil.generateAccessToken(username);
    }

    //  UPDATE ADMIN (no change)
    public Admin updateAdmin(String adminname, AdminUpdateRequest request) {

        logger.info("Updating admin: {}", adminname);

        Admin admin = adminDao.findByAdminname(adminname)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        if (request.getEmail() != null) {
            admin.setEmail(request.getEmail());
        }

        if (request.getPassword() != null && !request.getPassword().isEmpty()) {
            admin.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        return adminDao.save(admin);
    }
}