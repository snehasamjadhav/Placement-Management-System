package com.placementmanagement.service;

import com.placementmanagement.dto.request.ApplicationRequestDTO;
import com.placementmanagement.dto.request.ApplicationStatusUpdateDTO;
import com.placementmanagement.dto.response.ApplicationResponseDTO;
import com.placementmanagement.dto.response.PageResponseDTO;

public interface JobApplicationService {
    
    ApplicationResponseDTO applyForJob(ApplicationRequestDTO requestDTO);
    
    ApplicationResponseDTO updateStatus(Long id, ApplicationStatusUpdateDTO statusUpdateDTO);
    
    PageResponseDTO<ApplicationResponseDTO> getApplicationsByStudent(Long studentId, int pageNo, int pageSize);
    
    PageResponseDTO<ApplicationResponseDTO> getApplicationsByJob(Long jobId, int pageNo, int pageSize);
}
