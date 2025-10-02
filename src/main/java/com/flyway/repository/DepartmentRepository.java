package com.flyway.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.flyway.models.Department;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long>{

}
