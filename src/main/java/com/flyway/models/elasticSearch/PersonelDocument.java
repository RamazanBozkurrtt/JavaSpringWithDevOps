package com.flyway.models.elasticSearch;

import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(indexName = "personels")
public class PersonelDocument {

	@Id
    private String id;
	
    private String firstName;
    private String lastName;
    private String email;
    private String departmentName;
}
