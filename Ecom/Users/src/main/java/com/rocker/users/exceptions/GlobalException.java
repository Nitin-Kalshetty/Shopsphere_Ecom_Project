package com.rocker.users.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import com.rocker.users.exceptions.userExceptions.UserNotFoundException;

@RestControllerAdvice
public class GlobalException {
	
	@ExceptionHandler(BadRequestException.class)
	public ResponseEntity<ErrorResponse> handleBadRequest(BadRequestException ex,WebRequest request){
		return buildErrorResponse(HttpStatus.BAD_REQUEST, "Invalid Params Or Endpoint", ex.getMessage(), request);
	}

	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleUserNotFound(BadRequestException ex,WebRequest request){
		return buildErrorResponse(HttpStatus.NOT_FOUND, "User Not Found", ex.getMessage(), request);
	}
	
	private ResponseEntity<ErrorResponse> buildErrorResponse(HttpStatus status, String error, String message, WebRequest request) {
	    return ResponseEntity
	            .status(status)
	            .body(ErrorResponse.of(status, error, message, request.getDescription(false)));
	}

}
