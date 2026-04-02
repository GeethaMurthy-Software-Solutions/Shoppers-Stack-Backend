package com.robowaves.shopperstack.admin.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.robowaves.shopperstack.admin.dto.AdminLoginRequest;
import com.robowaves.shopperstack.admin.dto.Admin;
import com.robowaves.shopperstack.admin.dto.AdminUpdateRequest;
import com.robowaves.shopperstack.admin.service.AdminService;

import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private static final Logger logger = LoggerFactory.getLogger(AdminController.class);

    private final AdminService service;

    public AdminController(AdminService service) {
        this.service = service;
    }

    // 🔐 LOGIN (UPDATED)
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody AdminLoginRequest request) {

        logger.info("Admin login request received for: {}", request.getAdminname());

        // 🔥 Now returns both tokens
        Map<String, String> tokens = service.login(request);

        return ResponseEntity.ok().body(Map.of(
                "message", "Login successful",
                "accessToken", tokens.get("accessToken"),
                "refreshToken", tokens.get("refreshToken")
        ));
    }

    // REFRESH TOKEN (NEW API)
    @PostMapping("/refresh-token")
    public ResponseEntity<?> refreshToken(@RequestBody Map<String, String> request) {

        String refreshToken = request.get("refreshToken");

        logger.info("Refresh token request received");

        String newAccessToken = service.refreshAccessToken(refreshToken);

        return ResponseEntity.ok().body(Map.of(
                "accessToken", newAccessToken
        ));
    }

    // ✅ REGISTER
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody Admin request) {

        logger.info("Admin registration request received");

        service.register(request);

        return ResponseEntity.ok().body(
                Map.of("message", "Admin registered successfully")
        );
    }

    // ✅ UPDATE ADMIN
    @PutMapping("/update")
    public ResponseEntity<?> updateAdmin(Authentication authentication,
                                         @Valid @RequestBody AdminUpdateRequest request) {

        if (authentication == null) {
            return ResponseEntity.status(401).body("Unauthorized");
        }

        String adminname = authentication.getName();

        logger.info("Updating admin: {}", adminname);

        var updatedAdmin = service.updateAdmin(adminname, request);

        return ResponseEntity.ok().body(
                Map.of(
                        "message", "Admin updated successfully",
                        "data", updatedAdmin
                )
        );
    }
}