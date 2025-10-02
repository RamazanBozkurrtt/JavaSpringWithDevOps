package com.flyway.controller.abstracts;

import java.util.List;

import com.flyway.dto.UI.DepartmentDtoUI;
import com.flyway.dto.dtos.DepartmentDto;
import com.flyway.models.RootEntity;

public interface IDepartmentControllerImpl {
	
	RootEntity<DepartmentDto> getDepartmentById(Long id);
	
	RootEntity<List<DepartmentDto>> getDepartmentList();
	
	RootEntity<DepartmentDto> addDepartment(DepartmentDtoUI DtoUI);
	
	

}
