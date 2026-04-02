package com.robowaves.shopperstack.admin.dto;

public enum Role {
    ADMIN,
    SUPER_ADMIN,
    MANAGER,
    HR,
    SUPERVISER,
    CEO;

	boolean isBlank() {
		return false;
	}
}