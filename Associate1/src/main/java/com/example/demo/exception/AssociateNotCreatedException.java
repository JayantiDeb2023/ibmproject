package com.example.demo.exception;

public class AssociateNotCreatedException extends ApiException {
	private static final long serialVersionUID = 1L;

	public AssociateNotCreatedException(String message) {
		super(message);
	}
}
