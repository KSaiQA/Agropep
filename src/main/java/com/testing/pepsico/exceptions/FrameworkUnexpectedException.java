package com.testing.pepsico.exceptions;

@SuppressWarnings("serial")
public class FrameworkUnexpectedException extends RuntimeException {

	public FrameworkUnexpectedException(String message) {
		super(message);
	}

	public FrameworkUnexpectedException(String message, Throwable cause) {
		super(message, cause);
	}

}