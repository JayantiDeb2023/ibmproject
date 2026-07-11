package com.example.demo.exception;

public class SkillNotCreatedException extends ApiException {
	private static final long serialVersionUID = 1L;

	public SkillNotCreatedException(String message) {
		super(message);
	}
}
