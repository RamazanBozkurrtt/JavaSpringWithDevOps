package com.flyway.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ErrorMessage {

	private MessageType messageType;
	
	private String offStatic;
	
	
	public String prepareErrorMessage() {
		StringBuilder message = new StringBuilder();
		message.append(messageType.getMessage());
		if(offStatic!= null) {
			message.append(" : "+offStatic);
		}
		return message.toString();
	}
	
}
