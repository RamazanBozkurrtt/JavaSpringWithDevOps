package com.flyway.exceptions;

import lombok.Getter;

@Getter
public enum MessageType {
	
	NO_RECORD_EXIST("1001","Kayit Bulunamadi"),
	GENERAL_EXCEPTİON("9999","Genel Bir Hata Ulaştı");
	
	private String code;
	private String message;
	
	MessageType(String code, String message) {
		this.code=code;
		this.message=message;
	}

}
