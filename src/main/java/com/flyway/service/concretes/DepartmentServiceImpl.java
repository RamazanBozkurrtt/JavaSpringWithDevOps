package com.flyway.service.concretes;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flyway.configuration.mapper.DepartmentMapper;
import com.flyway.dto.UI.DepartmentDtoUI;
import com.flyway.dto.dtos.DepartmentDto;
import com.flyway.models.Department;
import com.flyway.repository.DepartmentRepository;
import com.flyway.service.abstracts.IDepartmentServiceImpl;

import jakarta.transaction.Transactional;

@Service
public class DepartmentServiceImpl implements IDepartmentServiceImpl{
	
	private final DepartmentRepository departmentRepo;
	
	@Autowired
	private DepartmentMapper departmentMapper;
	
	public DepartmentServiceImpl(DepartmentRepository departmentRepo) {
		this.departmentRepo = departmentRepo;
	}

	@Override
	public DepartmentDto getDepartmentById(Long id) {
		Optional<Department> option = departmentRepo.findById(id);
		return option.isEmpty() ? null : departmentMapper.toDtoFromEntity(option.get()) ;
		
	}

	@Override
	public List<DepartmentDto> getDepartmentList() {
		List<Department> departmentsDb = departmentRepo.findAll();
		return departmentMapper.toDtoListFromEntityList(departmentsDb);
	}

	@Override
	@Transactional
	public DepartmentDto addDepartment(DepartmentDtoUI DtoUI) {
		Department department = departmentMapper.toEntityFromDtoUI(DtoUI);
		departmentRepo.save(department);
		return departmentMapper.toDtoFromEntity(department);
	}

}
