package com.flyway.dto.UI;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentDtoUI {
	
	@NotNull
	private String name;
	
	@NotNull
	private String location;
	
	

}
