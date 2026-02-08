package com.worklog.entities;

import org.springframework.http.HttpStatus;

public class ErrorResponse {
	private int errorCode;
	private String message;
	private HttpStatus status;

	public int getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(int errorCode) {
		this.errorCode = errorCode;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public HttpStatus getStatus() {
		return status;
	}

	public void setStatus(HttpStatus status) {
		this.status = status;
	}

	public ErrorResponse(Builder builder) {
		this.errorCode = builder.errorCode;
		this.message = builder.message;
		this.status = builder.status;
	}

	public static class Builder {
		private int errorCode;
		private String message;
		private HttpStatus status;

		public Builder errorCode(int code) {
			this.errorCode = code;
			return this;
		}

		public Builder message(String message) {
			this.message = message;
			return this;
		}

		public Builder status(HttpStatus status) {
			this.status = status;
			return this;
		}

		public ErrorResponse build() {
			return new ErrorResponse(this);
		}
	}
}
