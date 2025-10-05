package com.flyway.exceptions;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApiErrorValidations<T> {
	
	private String id;
	
	private Date errorTime;
	
	private T errors;

}
