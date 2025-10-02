package com.flyway.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RootEntity<T> {
	
	private boolean status;
	
	private String errorMessage;
	
	private T data;
	
	
	
	public static <T> RootEntity<T> ok(T data){
		RootEntity<T> rootEntity = new RootEntity<>();
		rootEntity.setData(data);
		rootEntity.setErrorMessage(null);
		rootEntity.setStatus(true);
		return rootEntity;
	}
	
	public static <T> RootEntity<T> error(){
		RootEntity<T> rootEntity = new RootEntity<>();
		rootEntity.setData(null);
		rootEntity.setErrorMessage("Hata oluştu !");
		rootEntity.setStatus(false);
		return rootEntity;
	}
	
	
	

}
