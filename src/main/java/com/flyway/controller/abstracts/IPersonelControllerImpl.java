package com.flyway.controller.abstracts;

import java.util.List;

import com.flyway.dto.UI.PersonelDtoUI;
import com.flyway.dto.dtos.PersonelDto;
import com.flyway.models.RootEntity;
import com.flyway.models.elasticSearch.PersonelDocument;

public interface IPersonelControllerImpl {
	
	RootEntity<PersonelDto> getPersonelById(Long id);
	
	RootEntity<List<PersonelDto>> getPersonelList();
	
	RootEntity<PersonelDto> addPersonel(PersonelDtoUI DtoUI);
	
	RootEntity<List<PersonelDto>> getPersonelsByDepartmentId(Long id);
	
	RootEntity<List<PersonelDocument>> searchPersonel(String name);
	
	

}
