package com.flyway.handler;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Exception<M> {
	
	private String hostName;
	
	private String path;
	
	private Date createTime;
	
	private M errorMessage;

}
