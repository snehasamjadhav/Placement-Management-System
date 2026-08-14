package com.placementmanagement.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class JobRequestDTO {

    // This is the link to the company. We only need the ID from the client!
    @NotNull(message = "Company ID is mandatory")
    private Long companyId;

    @NotBlank(message = "Job title is mandatory")
    private String jobTitle;

    @NotBlank(message = "Job role is mandatory")
    private String jobRole;

    private String description;

    private String requiredSkills;

    @NotNull(message = "Minimum CGPA is mandatory")
    @Min(value = 0, message = "CGPA cannot be negative")
    private Double minCgpa;

    @NotNull(message = "Maximum backlogs limit is mandatory")
    @Min(value = 0, message = "Backlogs cannot be negative")
    private Integer maxBacklogs;

    @NotNull(message = "Salary package is mandatory")
    @Min(value = 0, message = "Salary cannot be negative")
    private Double salaryPackage;

    @NotNull(message = "Application deadline is mandatory")
    @Future(message = "Deadline must be in the future")
    private LocalDate applicationDeadline;

    // Getters and Setters
    public Long getCompanyId() { return companyId; }
    public void setCompanyId(Long companyId) { this.companyId = companyId; }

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
}
