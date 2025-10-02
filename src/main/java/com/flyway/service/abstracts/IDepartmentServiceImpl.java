package com.flyway.service.abstracts;

import java.util.List;

import com.flyway.dto.UI.DepartmentDtoUI;
import com.flyway.dto.dtos.DepartmentDto;
import com.flyway.models.RootEntity;

public interface IDepartmentServiceImpl {
	
	DepartmentDto getDepartmentById(Long id);
	
	List<DepartmentDto> getDepartmentList();
	
	DepartmentDto addDepartment(DepartmentDtoUI DtoUI);
	

}
