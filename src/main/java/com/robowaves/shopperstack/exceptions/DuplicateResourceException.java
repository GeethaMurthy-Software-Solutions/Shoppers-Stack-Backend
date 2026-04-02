package com.robowaves.shopperstack.exceptions;

@SuppressWarnings("serial")
public class DuplicateResourceException extends RuntimeException {
	String message;

	public DuplicateResourceException(String message) {
		this.message = message;
	}

	@Override
	public String getMessage() {
		return this.message;
	}
}