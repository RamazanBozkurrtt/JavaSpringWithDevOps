package com.flyway.elasticRepository;

import java.util.List;

import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import com.flyway.models.elasticSearch.PersonelDocument;

public interface PersonelElasticRepository extends ElasticsearchRepository<PersonelDocument, String> {
	
	List<PersonelDocument> findByFirstNameContaining(String firstName);

}
