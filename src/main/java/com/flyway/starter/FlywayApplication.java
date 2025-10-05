package com.flyway.starter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.elasticsearch.repository.config.EnableElasticsearchRepositories;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.flyway")
@EnableJpaRepositories(basePackages = {"com.flyway.repository"})
@ComponentScan(basePackages = {"com.flyway"})
@EntityScan(basePackages = {"com.flyway"})
@EnableElasticsearchRepositories(basePackages = {"com.flyway.elasticRepository"})
public class FlywayApplication {

	public static void main(String[] args) {
		SpringApplication.run(FlywayApplication.class, args);
	}

}
