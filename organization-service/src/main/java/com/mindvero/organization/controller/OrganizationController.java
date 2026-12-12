package com.mindvero.organization.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mindvero.organization.dto.OrganizationDto;
import com.mindvero.organization.service.OrganizationService;

import lombok.AllArgsConstructor;

@RequestMapping("api/organizations")
@RestController
@AllArgsConstructor
public class OrganizationController {

	private OrganizationService organizationService;

	@PostMapping
	public ResponseEntity<OrganizationDto> saveOrganization(@RequestBody OrganizationDto organizationDto) {
		OrganizationDto savedOrganizationDto = organizationService.saveOrganization(organizationDto);
		return new ResponseEntity<>(savedOrganizationDto, HttpStatus.CREATED);
	}
	
	@GetMapping("/{organizationCode}")
	public ResponseEntity<OrganizationDto> findOrganizationByCode(@PathVariable String organizationCode){
		OrganizationDto getOrganizationDto = organizationService.getOrganizationByCode(organizationCode);
		return ResponseEntity.ok(getOrganizationDto);
	}
}
