package com.placementmanagement.service;

import com.placementmanagement.dto.request.JobRequestDTO;
import com.placementmanagement.dto.response.JobResponseDTO;
import com.placementmanagement.dto.response.PageResponseDTO;

public interface JobService {
    
    JobResponseDTO addJob(JobRequestDTO requestDTO);
    
    JobResponseDTO getJobById(Long id);
    
    JobResponseDTO updateJob(Long id, JobRequestDTO requestDTO);
    
    void deactivateJob(Long id);
    
    PageResponseDTO<JobResponseDTO> searchJobs(String keyword, Long companyId, Boolean isActive, 
                                               int pageNo, int pageSize, String sortBy, String sortDir);
}
