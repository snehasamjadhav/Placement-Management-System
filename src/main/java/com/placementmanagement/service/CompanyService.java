package com.placementmanagement.service;

import com.placementmanagement.dto.request.CompanyRequestDTO;
import com.placementmanagement.dto.response.CompanyResponseDTO;
import com.placementmanagement.dto.response.PageResponseDTO;

public interface CompanyService {
    
    CompanyResponseDTO addCompany(CompanyRequestDTO requestDTO);
    
    CompanyResponseDTO getCompanyById(Long id);
    
    CompanyResponseDTO updateCompany(Long id, CompanyRequestDTO requestDTO);
    
    void deactivateCompany(Long id);
    
    PageResponseDTO<CompanyResponseDTO> searchCompanies(String keyword, Boolean isActive, 
                                                        int pageNo, int pageSize, String sortBy, String sortDir);
}
