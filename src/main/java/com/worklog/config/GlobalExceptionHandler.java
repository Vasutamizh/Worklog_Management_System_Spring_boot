package com.worklog.config;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.worklog.entities.ApiResponse;
import com.worklog.entities.ErrorResponse;
import com.worklog.exceptions.BaseException;
import com.worklog.exceptions.ValidationException;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ValidationException.class)
	public ApiResponse<ErrorResponse> handleBaseException(ValidationException ex, HttpServletRequest request) {
		ErrorResponse error = new ErrorResponse.Builder().errorCode(ex.getErrorCode()).message(ex.getMessage())
				.status(ex.getStatus()).build();

		return ApiResponse.error("Data Validation Failed!", error, request.getRequestURI());
	}

	@ExceptionHandler(BaseException.class)
	public ApiResponse<ErrorResponse> handleBaseException(BaseException ex, HttpServletRequest request) {
		ErrorResponse error = new ErrorResponse.Builder().errorCode(ex.getErrorCode()).message(ex.getMessage())
				.status(ex.getStatus()).build();

		return ApiResponse.error("Exception Occured", error, request.getRequestURI());
	}

	@ExceptionHandler(Exception.class)
	public ApiResponse<ErrorResponse> handleGeneralException(Exception ex, HttpServletRequest request) {
		ErrorResponse error = new ErrorResponse.Builder().message(ex.getMessage())
				.status(HttpStatus.INTERNAL_SERVER_ERROR).build();

		return ApiResponse.error("Internal Server Error", error, request.getRequestURI());
	}

}
