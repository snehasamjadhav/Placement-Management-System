package com.placementmanagement.controller;

import com.placementmanagement.dto.request.CompanyRequestDTO;
import com.placementmanagement.dto.response.CompanyResponseDTO;
import com.placementmanagement.dto.response.PageResponseDTO;
import com.placementmanagement.service.CompanyService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/companies")
public class CompanyController {

    private final CompanyService companyService;

    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @PostMapping
    public ResponseEntity<CompanyResponseDTO> addCompany(@Valid @RequestBody CompanyRequestDTO requestDTO) {
        CompanyResponseDTO responseDTO = companyService.addCompany(requestDTO);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompanyResponseDTO> getCompanyById(@PathVariable Long id) {
        CompanyResponseDTO responseDTO = companyService.getCompanyById(id);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @GetMapping("/search")
    public ResponseEntity<PageResponseDTO<CompanyResponseDTO>> searchCompanies(
            @RequestParam(value = "keyword", required = false) String keyword,
            @RequestParam(value = "isActive", required = false) Boolean isActive,
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "id", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir
    ) {
        PageResponseDTO<CompanyResponseDTO> response = companyService.searchCompanies(
                keyword, isActive, pageNo, pageSize, sortBy, sortDir);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CompanyResponseDTO> updateCompany(
            @PathVariable Long id, 
            @Valid @RequestBody CompanyRequestDTO requestDTO) {
        CompanyResponseDTO responseDTO = companyService.updateCompany(id, requestDTO);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deactivateCompany(@PathVariable Long id) {
        companyService.deactivateCompany(id);
        return new ResponseEntity<>("Company deactivated successfully.", HttpStatus.OK);
    }
}
