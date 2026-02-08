package com.worklog.exceptions;

import org.springframework.http.HttpStatus;

public class AuthenticationException extends BaseException {

	private static final long serialVersionUID = 8174340935373012977L;

	public AuthenticationException(String message, int errorCode, HttpStatus status) {
		super(message, errorCode, status);
	}

}
