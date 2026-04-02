package com.robowaves.shopperstack.exceptions;

@SuppressWarnings("serial")
public class ResourceNotFoundException extends RuntimeException {
	String message;

	public ResourceNotFoundException(String message) {
		this.message = message;
	}

	@Override
	public String getMessage() {
		return this.message;
	}
}
