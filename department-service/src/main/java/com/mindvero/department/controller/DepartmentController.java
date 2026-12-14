package com.mindvero.department.controller;

import org.springframework.context.annotation.Description;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mindvero.department.dto.DepartmentDto;
import com.mindvero.department.service.DepartmentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(
		name = "Department Service - Department Controller",
		description =  "Department Controller exposes Rest apis for department service"
		)
@RestController
@RequestMapping("/department/api")
public class DepartmentController {

	private DepartmentService departmentService;

	public DepartmentController(DepartmentService departmentService) {
		this.departmentService = departmentService;
	}

	@Operation(
			summary = "Save Department Rest api",
			description = "Save Department Rest api is used to save the department object in database"
			)
	
	@ApiResponse(
			responseCode = "201",
			description = "HTTP status 201 created"
			)
	@PostMapping()
	public ResponseEntity<DepartmentDto> saveDepartment(@RequestBody DepartmentDto dto) {
		DepartmentDto serviceDto = departmentService.saveDepartment(dto);
		return new ResponseEntity<>(serviceDto, HttpStatus.CREATED);
	}

	
	@Operation(
			summary = "Get Department Rest api",
			description = "Get Department Rest api is used to get the department object from the database"
			)
	
	@ApiResponse(
			responseCode = "200",
			description = "HTTP status 200 success"
			)
	@GetMapping("/{code}")
	public ResponseEntity<DepartmentDto> getDepartmentByCode(@PathVariable String code) {
		DepartmentDto serviceDto = departmentService.getDepartentBCode(code);
		return ResponseEntity.ok(serviceDto);
	}
}
