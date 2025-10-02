package com.flyway.service.abstracts;

import java.util.List;

import com.flyway.dto.UI.PersonelDtoUI;
import com.flyway.dto.dtos.PersonelDto;
import com.flyway.models.RootEntity;

public interface IPersonelServiceImpl {
	
	PersonelDto getPersonelById(Long id);
	
	List<PersonelDto> getPersonelList();
	
	PersonelDto addPersonel(PersonelDtoUI DtoUI);
	
	List<PersonelDto> getPersonelsByDepartmentId(Long id);

}
