package com.placementmanagement.service.impl;

import com.placementmanagement.dto.request.CompanyRequestDTO;
import com.placementmanagement.dto.response.CompanyResponseDTO;
import com.placementmanagement.dto.response.PageResponseDTO;
import com.placementmanagement.entity.Company;
import com.placementmanagement.exception.DuplicateResourceException;
import com.placementmanagement.exception.ResourceNotFoundException;
import com.placementmanagement.mapper.CompanyMapper;
import com.placementmanagement.repository.CompanyRepository;
import com.placementmanagement.service.CompanyService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;

    public CompanyServiceImpl(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    @Override
    public CompanyResponseDTO addCompany(CompanyRequestDTO requestDTO) {
        if (companyRepository.findByEmail(requestDTO.getEmail()).isPresent()) {
            throw new DuplicateResourceException("Company with email " + requestDTO.getEmail() + " already exists.");
        }
        if (companyRepository.findByName(requestDTO.getName()).isPresent()) {
            throw new DuplicateResourceException("Company with name " + requestDTO.getName() + " already exists.");
        }

        Company company = CompanyMapper.mapToEntity(requestDTO);
        Company savedCompany = companyRepository.save(company);
        return CompanyMapper.mapToResponseDTO(savedCompany);
    }

    @Override
    public CompanyResponseDTO getCompanyById(Long id) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found with id: " + id));
        return CompanyMapper.mapToResponseDTO(company);
    }

    @Override
    public CompanyResponseDTO updateCompany(Long id, CompanyRequestDTO requestDTO) {
        Company existingCompany = companyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found with id: " + id));

        // Check if updating to an email that already belongs to another company
        companyRepository.findByEmail(requestDTO.getEmail())
                .ifPresent(company -> {
                    if (!company.getId().equals(id)) {
                        throw new DuplicateResourceException("Email " + requestDTO.getEmail() + " is already in use by another company.");
                    }
                });

        existingCompany.setName(requestDTO.getName());
        existingCompany.setEmail(requestDTO.getEmail());
        existingCompany.setWebsite(requestDTO.getWebsite());
        existingCompany.setDescription(requestDTO.getDescription());
        existingCompany.setContactPerson(requestDTO.getContactPerson());
        existingCompany.setContactPhone(requestDTO.getContactPhone());

        Company updatedCompany = companyRepository.save(existingCompany);
        return CompanyMapper.mapToResponseDTO(updatedCompany);
    }

    @Override
    public void deactivateCompany(Long id) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found with id: " + id));
        company.setIsActive(false);
        companyRepository.save(company);
    }

    @Override
    public PageResponseDTO<CompanyResponseDTO> searchCompanies(String keyword, Boolean isActive, 
                                                               int pageNo, int pageSize, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();
        
        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
        Page<Company> companiesPage = companyRepository.searchCompanies(keyword, isActive, pageable);
        
        List<CompanyResponseDTO> content = companiesPage.getContent().stream()
                .map(CompanyMapper::mapToResponseDTO)
                .collect(Collectors.toList());
                
        return new PageResponseDTO<>(content, companiesPage.getNumber(), companiesPage.getSize(), 
                                     companiesPage.getTotalElements(), companiesPage.getTotalPages(), 
                                     companiesPage.isLast());
    }
}
