package com.placementmanagement.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class JobResponseDTO {

    private Long id;
    
    // Instead of sending just the companyId, we send a nested CompanyResponseDTO 
    // so the client has all the company details (name, website, etc.) for display!
    private CompanyResponseDTO company;
    
    private String jobTitle;
    private String jobRole;
    private String description;
    private String requiredSkills;
    private Double minCgpa;
    private Integer maxBacklogs;
    private Double salaryPackage;
    private LocalDate applicationDeadline;
    private Boolean isActive;
    private LocalDateTime createdAt;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public CompanyResponseDTO getCompany() { return company; }
    public void setCompany(CompanyResponseDTO company) { this.company = company; }

    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }

    public String getJobRole() { return jobRole; }
    public void setJobRole(String jobRole) { this.jobRole = jobRole; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getRequiredSkills() { return requiredSkills; }
    public void setRequiredSkills(String requiredSkills) { this.requiredSkills = requiredSkills; }

    public Double getMinCgpa() { return minCgpa; }
    public void setMinCgpa(Double minCgpa) { this.minCgpa = minCgpa; }

    public Integer getMaxBacklogs() { return maxBacklogs; }
    public void setMaxBacklogs(Integer maxBacklogs) { this.maxBacklogs = maxBacklogs; }

    public Double getSalaryPackage() { return salaryPackage; }
    public void setSalaryPackage(Double salaryPackage) { this.salaryPackage = salaryPackage; }

    public LocalDate getApplicationDeadline() { return applicationDeadline; }
    public void setApplicationDeadline(LocalDate applicationDeadline) { this.applicationDeadline = applicationDeadline; }

    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
