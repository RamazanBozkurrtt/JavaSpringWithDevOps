package com.flyway.models.elasticSearch;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Document(indexName = "departments")
public class DepartmentDocument {
	
    @Id
    private String id;

    private String name;
    private String location;

    private List<String> personelNames;
	
}
