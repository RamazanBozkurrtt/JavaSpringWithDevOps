package com.flyway.controller.concretes;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flyway.controller.abstracts.IDepartmentControllerImpl;
import com.flyway.dto.UI.DepartmentDtoUI;
import com.flyway.dto.dtos.DepartmentDto;
import com.flyway.models.RootEntity;
import com.flyway.service.concretes.DepartmentServiceImpl;

import jakarta.validation.Valid;

@RestController
@RequestMapping(path = "rest/api/department")
public class DepartmentControllerImpl extends RestBaseController implements IDepartmentControllerImpl{
	
	private final DepartmentServiceImpl departmentService;
	
	public DepartmentControllerImpl(DepartmentServiceImpl departmentService) {
		this.departmentService = departmentService;
		
	}

	@Override
	@GetMapping("/getDepartmentById/{id}")
	public RootEntity<DepartmentDto> getDepartmentById(@PathVariable(required = true) @Valid Long id) {
		return ok(departmentService.getDepartmentById(id));
	}

	@Override
	@GetMapping("/getDepartmentList")
	public RootEntity<List<DepartmentDto>> getDepartmentList() {
		return ok(departmentService.getDepartmentList());
	}

	@Override
	@PostMapping("/addDepartment")
	public RootEntity<DepartmentDto> addDepartment(@RequestBody(required = true) DepartmentDtoUI departmentDtoUI) {
		return ok(departmentService.addDepartment(departmentDtoUI));
	}

}
