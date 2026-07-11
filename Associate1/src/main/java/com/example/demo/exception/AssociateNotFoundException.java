package com.example.demo.exception;

public class AssociateNotFoundException extends ApiException {
	private static final long serialVersionUID = 1L;

	public AssociateNotFoundException(String message) {
		super(message);
	}
}
