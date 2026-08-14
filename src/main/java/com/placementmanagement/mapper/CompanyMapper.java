package com.placementmanagement.mapper;

import com.placementmanagement.dto.request.CompanyRequestDTO;
import com.placementmanagement.dto.response.CompanyResponseDTO;
import com.placementmanagement.entity.Company;

public class CompanyMapper {

    public static Company mapToEntity(CompanyRequestDTO requestDTO) {
        if (requestDTO == null) return null;
        
        Company company = new Company();
        company.setName(requestDTO.getName());
        company.setEmail(requestDTO.getEmail());
        company.setWebsite(requestDTO.getWebsite());
        company.setDescription(requestDTO.getDescription());
        company.setContactPerson(requestDTO.getContactPerson());
        company.setContactPhone(requestDTO.getContactPhone());
        return company;
    }

    public static CompanyResponseDTO mapToResponseDTO(Company company) {
        if (company == null) return null;
        
        CompanyResponseDTO responseDTO = new CompanyResponseDTO();
        responseDTO.setId(company.getId());
        responseDTO.setName(company.getName());
        responseDTO.setEmail(company.getEmail());
        responseDTO.setWebsite(company.getWebsite());
        responseDTO.setDescription(company.getDescription());
        responseDTO.setContactPerson(company.getContactPerson());
        responseDTO.setContactPhone(company.getContactPhone());
        responseDTO.setIsActive(company.getIsActive());
        responseDTO.setCreatedAt(company.getCreatedAt());
        return responseDTO;
    }
}
