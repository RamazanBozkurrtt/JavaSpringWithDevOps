package com.flyway.configuration.mapper;

import org.mapstruct.Mapper;

import com.flyway.dto.UI.DepartmentDtoUI;
import com.flyway.dto.dtos.DepartmentDto;
import com.flyway.models.Department;


@Mapper(componentModel = "spring")
public interface DepartmentMapper extends BaseMapper<Department, DepartmentDto, DepartmentDtoUI>{

}
