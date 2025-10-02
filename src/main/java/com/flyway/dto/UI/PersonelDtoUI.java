package com.flyway.dto.UI;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PersonelDtoUI {
	
	@NotNull
	@Size(max = 30)
	private String firstName;
	
	@NotNull
	@Size(max = 30)
	private String lastName;
	
	@NotNull
	@Email
	@Size(max = 85)
	private String email;
	
	@NotNull
	private Long department_id;

}
