package com.worklog.exceptions;

import org.springframework.http.HttpStatus;

public class ValidationException extends BaseException {

	private static final long serialVersionUID = 7209047678362392573L;

	public ValidationException(String message, int errorCode, HttpStatus status) {
		super(message, errorCode, status);
	}

}
