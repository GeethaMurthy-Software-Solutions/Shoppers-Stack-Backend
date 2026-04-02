package com.robowaves.shopperstack.admin.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class AdminLoginRequest {

    @NotBlank(message = "Adminname is required")
    private String adminname;

    @NotBlank(message = "Password is required")
    private String password;
}