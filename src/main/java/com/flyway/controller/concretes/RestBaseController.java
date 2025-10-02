package com.flyway.controller.concretes;

import com.flyway.models.RootEntity;

public class RestBaseController {
	
	public <T> RootEntity<T> ok(T data){
		return RootEntity.ok(data);
	}
	
	public <T> RootEntity<T> error(){
		return RootEntity.error();
	}
}
