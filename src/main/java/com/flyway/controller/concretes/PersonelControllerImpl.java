package com.flyway.controller.concretes;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flyway.controller.abstracts.IPersonelControllerImpl;
import com.flyway.dto.UI.PersonelDtoUI;
import com.flyway.dto.dtos.PersonelDto;
import com.flyway.models.RootEntity;
import com.flyway.models.elasticSearch.PersonelDocument;
import com.flyway.service.abstracts.IPersonelServiceImpl;

import jakarta.validation.Valid;

@RestController
@RequestMapping(path = "rest/api/personel")
public class PersonelControllerImpl extends RestBaseController implements IPersonelControllerImpl{

    private final IPersonelServiceImpl personelService;
    
    public PersonelControllerImpl(IPersonelServiceImpl personelService) {
        this.personelService = personelService;
    }
	
	@Override
	@GetMapping("/getPersonelById/{id}")
	public RootEntity<PersonelDto> getPersonelById(@PathVariable(required = true) @Valid Long id) {
		return ok(personelService.getPersonelById(id));
	}

	@Override
	@GetMapping("/getPersonelList")
	public RootEntity<List<PersonelDto>> getPersonelList() {
		return ok(personelService.getPersonelList());
	}

	@Override
	@PostMapping("/addPersonel")
	public RootEntity<PersonelDto> addPersonel(@RequestBody(required = true) @Valid PersonelDtoUI DtoUI) {
		return ok(personelService.addPersonel(DtoUI));
	}

	@Override
	@GetMapping("/getPersonelsByDepartmentID/{id}")
	public RootEntity<List<PersonelDto>> getPersonelsByDepartmentId(@PathVariable(required = true) @Valid Long id) {
		System.out.println("selam");
		return ok(personelService.getPersonelsByDepartmentId(id));
	}

	@Override
	@GetMapping("searchPersonel/{name}")
	public RootEntity<List<PersonelDocument>> searchPersonel(@PathVariable(required = true) String name) {
		return ok(personelService.searchPersonel(name.toString()));
	}

}
