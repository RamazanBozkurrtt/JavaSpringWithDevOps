package com.flyway.elasticRepository;

import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import com.flyway.models.elasticSearch.DepartmentDocument;

public interface DepartmentElasticRepository extends ElasticsearchRepository<DepartmentDocument, String> {

}
