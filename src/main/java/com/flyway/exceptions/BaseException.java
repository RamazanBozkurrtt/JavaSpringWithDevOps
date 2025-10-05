package com.flyway.exceptions;

public class BaseException extends RuntimeException {
	
	BaseException() {
		
	}

	
	public BaseException(ErrorMessage message) {
		super(message.prepareErrorMessage());
	}
}
