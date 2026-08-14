package com.placementmanagement.mapper;

import com.placementmanagement.dto.request.JobRequestDTO;
import com.placementmanagement.dto.response.JobResponseDTO;
import com.placementmanagement.entity.Job;

public class JobMapper {

    public static Job mapToEntity(JobRequestDTO requestDTO) {
        if (requestDTO == null) return null;

        Job job = new Job();
        job.setJobTitle(requestDTO.getJobTitle());
        job.setJobRole(requestDTO.getJobRole());
        job.setDescription(requestDTO.getDescription());
        job.setRequiredSkills(requestDTO.getRequiredSkills());
        job.setMinCgpa(requestDTO.getMinCgpa());
        job.setMaxBacklogs(requestDTO.getMaxBacklogs());
        job.setSalaryPackage(requestDTO.getSalaryPackage());
        job.setApplicationDeadline(requestDTO.getApplicationDeadline());
        
        // Note: We do NOT map the Company entity here. 
        // The Service layer will fetch the Company by ID and set it.
        return job;
    }

    public static JobResponseDTO mapToResponseDTO(Job job) {
        if (job == null) return null;

        JobResponseDTO responseDTO = new JobResponseDTO();
        responseDTO.setId(job.getId());
        responseDTO.setJobTitle(job.getJobTitle());
        responseDTO.setJobRole(job.getJobRole());
        responseDTO.setDescription(job.getDescription());
        responseDTO.setRequiredSkills(job.getRequiredSkills());
        responseDTO.setMinCgpa(job.getMinCgpa());
        responseDTO.setMaxBacklogs(job.getMaxBacklogs());
        responseDTO.setSalaryPackage(job.getSalaryPackage());
        responseDTO.setApplicationDeadline(job.getApplicationDeadline());
        responseDTO.setIsActive(job.getIsActive());
        responseDTO.setCreatedAt(job.getCreatedAt());

        // Call the CompanyMapper to map the nested Company object!
        if (job.getCompany() != null) {
            responseDTO.setCompany(CompanyMapper.mapToResponseDTO(job.getCompany()));
        }

        return responseDTO;
    }
}
