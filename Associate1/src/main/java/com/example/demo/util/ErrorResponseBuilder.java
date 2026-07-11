package com.example.demo.util;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.example.demo.exception.ApiException;

public final class ErrorResponseBuilder {

	private ErrorResponseBuilder() {
	}

	public static ResponseEntity<?> notFound(ApiException e) {
		e.setErrorReportringTime(System.currentTimeMillis());
		e.setStatusCode(HttpStatus.NOT_FOUND.value());

		StringBuffer sb = new StringBuffer();
		sb.append(e.getMessage());
		sb.append(e.getErrorReportringTime());
		sb.append(e.getStatusCode());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(sb);
	}
}
