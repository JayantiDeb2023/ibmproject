package com.example.demo.exception;

public class SkillNotFoundException extends ApiException {
	private static final long serialVersionUID = 1L;

	public SkillNotFoundException(String message) {
		super(message);
	}
}
