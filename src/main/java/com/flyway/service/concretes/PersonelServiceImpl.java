package com.flyway.service.concretes;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flyway.configuration.mapper.DepartmentMapper;
import com.flyway.configuration.mapper.PersonelMapper;
import com.flyway.dto.UI.PersonelDtoUI;
import com.flyway.dto.dtos.PersonelDto;
import com.flyway.models.Department;
import com.flyway.models.Personel;
import com.flyway.repository.DepartmentRepository;
import com.flyway.repository.PersonelRepository;
import com.flyway.service.abstracts.IPersonelServiceImpl;

import jakarta.transaction.Transactional;

@Service
public class PersonelServiceImpl implements IPersonelServiceImpl{
	
    private final PersonelRepository personelRepository;
   
    @Autowired
    private PersonelMapper personelMapper;
    
    private final DepartmentRepository departmentRepository;

    public PersonelServiceImpl(PersonelRepository personelRepository,
                                DepartmentRepository departmentRepository) {
        this.personelRepository = personelRepository;
        this.departmentRepository = departmentRepository;
    }
	

	@Override
	public PersonelDto getPersonelById(Long id) {
		Optional<Personel> option = personelRepository.findById(id);
		if(option.isEmpty()) {
			return null;
		}
		return personelMapper.toDtoFromEntity(option.get());
	}

	@Override
	public List<PersonelDto> getPersonelList() {
		List<Personel> dbPersonelList = personelRepository.findAll();
		return personelMapper.toDtoListFromEntityList(dbPersonelList);
	}
	
	private Department findDepartmentById(Long id) {
		Optional<Department> option = departmentRepository.findById(id);
		return option.orElse(null);
	}

	@Override
	@Transactional
	public PersonelDto addPersonel(PersonelDtoUI DtoUI) {
		Personel dbPersonel = personelMapper.toEntityFromDtoUI(DtoUI);
		Department department = findDepartmentById(DtoUI.getDepartment_id());
		
		dbPersonel.setDepartment(department);
		personelRepository.save(dbPersonel);
		
		return personelMapper.toDtoFromEntity(dbPersonel);
	}
	
	@Override
	public List<PersonelDto> getPersonelsByDepartmentId(Long id) {
		Department department = findDepartmentById(id);
		//List<Personel> personels = department.getPersonels();
		return null;//personelMapper.toDtoListFromEntityList(personels);
	}

}
