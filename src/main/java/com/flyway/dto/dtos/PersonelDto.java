package com.flyway.dto.dtos;

import com.flyway.models.Department;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PersonelDto {
	
	private Long id;
	
	private String firstName;
	
	private String lastName;
	
	private String email;
	
	private Department department;

}
