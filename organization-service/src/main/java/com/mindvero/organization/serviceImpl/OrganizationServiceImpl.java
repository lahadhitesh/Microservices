package com.mindvero.organization.serviceImpl;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.mindvero.organization.dto.OrganizationDto;
import com.mindvero.organization.entity.Organization;
import com.mindvero.organization.mapper.OrganizationMapper;
import com.mindvero.organization.repository.OrganizationRepository;
import com.mindvero.organization.service.OrganizationService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class OrganizationServiceImpl implements OrganizationService {

	private OrganizationRepository organizationRepository;
	
	@Override
	public OrganizationDto saveOrganization(OrganizationDto organizationDto) {
		Organization organization = OrganizationMapper.mapToEntity(organizationDto);
		Organization savedOrganization = organizationRepository.save(organization);
		return OrganizationMapper.mapToDto(savedOrganization);
	}

	@Override
	public OrganizationDto getOrganizationByCode(String organizationCode) {
		Organization getOrganization = organizationRepository.findByOrganizationCode(organizationCode);
		
		 if (getOrganization == null) {
		        throw new ResponseStatusException(
		                HttpStatus.NOT_FOUND,
		                "Organization not found with code: " + organizationCode
		        );
		    }
		
		return OrganizationMapper.mapToDto(getOrganization);
	}

}
