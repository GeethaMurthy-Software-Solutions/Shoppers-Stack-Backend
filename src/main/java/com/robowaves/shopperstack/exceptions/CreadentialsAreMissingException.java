package com.robowaves.shopperstack.exceptions;

@SuppressWarnings("serial")
public class CreadentialsAreMissingException extends RuntimeException{
	String message;

	public CreadentialsAreMissingException(String message) {
		this.message = message;
	}

	@Override
	public String getMessage() {
		return this.message;
	}
}
