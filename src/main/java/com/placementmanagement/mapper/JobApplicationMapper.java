package com.placementmanagement.mapper;

import com.placementmanagement.dto.request.ApplicationRequestDTO;
import com.placementmanagement.dto.response.ApplicationResponseDTO;
import com.placementmanagement.entity.JobApplication;

public class JobApplicationMapper {

    public static JobApplication mapToEntity(ApplicationRequestDTO requestDTO) {
        if (requestDTO == null) return null;
        
        JobApplication application = new JobApplication();
        application.setRemarks(requestDTO.getRemarks());
        return application;
    }

    public static ApplicationResponseDTO mapToResponseDTO(JobApplication application) {
        if (application == null) return null;

        ApplicationResponseDTO responseDTO = new ApplicationResponseDTO();
        responseDTO.setId(application.getId());
        responseDTO.setStatus(application.getStatus());
        responseDTO.setAppliedAt(application.getAppliedAt());
        responseDTO.setRemarks(application.getRemarks());

        // Map nested entities safely
        if (application.getStudent() != null) {
            responseDTO.setStudent(StudentMapper.mapToResponseDTO(application.getStudent()));
        }
        if (application.getJob() != null) {
            responseDTO.setJob(JobMapper.mapToResponseDTO(application.getJob()));
        }

        return responseDTO;
    }
}
