package com.flyway.handler;


import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import com.flyway.exceptions.ApiErrorValidations;
import com.flyway.exceptions.BaseException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(value = {BaseException.class})
	public ResponseEntity<ApiError> handleBaseException(BaseException ex,WebRequest request){

		return  ResponseEntity.badRequest().body(createApiError(ex.getMessage(), request));
	}
	
	private <M> ApiError<M> createApiError(M message,WebRequest request){
		ApiError<M> apierror = new ApiError<>();
		
		Exception<M> exception = new Exception<>();
		exception.setCreateTime(new Date());
		exception.setHostName(getHostName());
		exception.setPath(request.getDescription(false).substring(4));
		exception.setErrorMessage(message);
		
		apierror.setException(exception);
		apierror.setStatus(HttpStatus.BAD_REQUEST.value());
		
		return apierror;
	}
	
	private String getHostName() {
		try {
			return InetAddress.getLocalHost().getHostName();
		} catch (UnknownHostException e) {
			System.out.println("Hata oluştu"+e.getMessage());
		}
		return null;
	}
	

	
	private List<String> addValueToList(List<String> list, String value){
		list.add(value);
		return list;
	}
	
	@ExceptionHandler(exception = MethodArgumentNotValidException.class)
	public ResponseEntity<ApiErrorValidations> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
		Map<String, List<String>> result = new HashMap<String,List<String>>();
		
		for (ObjectError error : ex.getBindingResult().getAllErrors()) {
			String fieldName = ((FieldError)error).getField();
			
			if(result.containsKey(result)) {
				result.put(fieldName, addValueToList(result.get(fieldName), error.getDefaultMessage()));
			}else {
				result.put(fieldName, addValueToList(new ArrayList<String>(), error.getDefaultMessage()));
			}
		}
		return ResponseEntity.badRequest().body(getResponseEntity(result));
	}
	
	private <T> ApiErrorValidations<T> getResponseEntity(T errors) {
		ApiErrorValidations<T> apierror = new ApiErrorValidations<>();
		
		apierror.setErrors(errors);
		apierror.setErrorTime(new Date());
		apierror.setId(UUID.randomUUID().toString());
		
		return apierror;
	}
}







