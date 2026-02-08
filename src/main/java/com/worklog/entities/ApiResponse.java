package com.worklog.entities;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ApiResponse<T> {

	private boolean success;
	private String message;
	private T data;
	private T errors;
	private LocalDateTime timestamp;
	private String path;

	public ApiResponse() {

	}

	public ApiResponse(boolean success, String message, T data, T errors, LocalDateTime timestamp,
			String path) {
		super();
		this.success = success;
		this.message = message;
		this.data = data;
		this.errors = errors;
		this.timestamp = timestamp;
		this.path = path;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}

	public T getErrors() {
		return errors;
	}

	public void setErrors(T errors) {
		this.errors = errors;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	public static <T> ApiResponse<T> success(String message, T data) {
		return new ApiResponse<>(true, message, data, null, LocalDateTime.now(), null);
	}

	public static <T> ApiResponse<T> error(String message, T error, String path) {
		return new ApiResponse<>(false, message, null, error, LocalDateTime.now(), path);
	}
}
