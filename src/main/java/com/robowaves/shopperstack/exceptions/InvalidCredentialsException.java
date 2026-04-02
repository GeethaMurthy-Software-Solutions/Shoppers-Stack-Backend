package com.robowaves.shopperstack.exceptions;

@SuppressWarnings("serial")
public class InvalidCredentialsException extends RuntimeException {
	String message;

	public InvalidCredentialsException(String message) {
		this.message = message;
	}

	@Override
	public String getMessage() {
		return this.message;
	}
}
