package com.placementmanagement.service.impl;

import com.placementmanagement.dto.request.ApplicationRequestDTO;
import com.placementmanagement.dto.request.ApplicationStatusUpdateDTO;
import com.placementmanagement.dto.response.ApplicationResponseDTO;
import com.placementmanagement.dto.response.PageResponseDTO;
import com.placementmanagement.entity.Job;
import com.placementmanagement.entity.JobApplication;
import com.placementmanagement.entity.Student;
import com.placementmanagement.exception.DuplicateResourceException;
import com.placementmanagement.exception.ResourceNotFoundException;
import com.placementmanagement.mapper.JobApplicationMapper;
import com.placementmanagement.repository.JobApplicationRepository;
import com.placementmanagement.repository.JobRepository;
import com.placementmanagement.repository.StudentRepository;
import com.placementmanagement.service.JobApplicationService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class JobApplicationServiceImpl implements JobApplicationService {

    private final JobApplicationRepository applicationRepository;
    private final StudentRepository studentRepository;
    private final JobRepository jobRepository;

    public JobApplicationServiceImpl(JobApplicationRepository applicationRepository, 
                                     StudentRepository studentRepository, 
                                     JobRepository jobRepository) {
        this.applicationRepository = applicationRepository;
        this.studentRepository = studentRepository;
        this.jobRepository = jobRepository;
    }

    @Override
    public ApplicationResponseDTO applyForJob(ApplicationRequestDTO requestDTO) {
        // 1. Check if the application already exists
        if (applicationRepository.existsByStudentIdAndJobId(requestDTO.getStudentId(), requestDTO.getJobId())) {
            throw new DuplicateResourceException("Student has already applied for this job.");
        }

        // 2. Fetch the Student and the Job
        Student student = studentRepository.findById(requestDTO.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + requestDTO.getStudentId()));
                
        Job job = jobRepository.findById(requestDTO.getJobId())
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + requestDTO.getJobId()));

        // 3. Business Logic: Check basic eligibility
        if (student.getCgpa() < job.getMinCgpa()) {
            throw new RuntimeException("Student CGPA (" + student.getCgpa() + ") is below the required minimum (" + job.getMinCgpa() + ") for this job.");
        }
        if (student.getActiveBacklogs() > job.getMaxBacklogs()) {
            throw new RuntimeException("Student has too many active backlogs for this job.");
        }

        // 4. Create and save the application
        JobApplication application = JobApplicationMapper.mapToEntity(requestDTO);
        application.setStudent(student);
        application.setJob(job);
        
        JobApplication savedApplication = applicationRepository.save(application);
        return JobApplicationMapper.mapToResponseDTO(savedApplication);
    }

    @Override
    public ApplicationResponseDTO updateStatus(Long id, ApplicationStatusUpdateDTO statusUpdateDTO) {
        JobApplication application = applicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job Application not found with id: " + id));
                
        application.setStatus(statusUpdateDTO.getStatus());
        if (statusUpdateDTO.getRemarks() != null) {
            application.setRemarks(statusUpdateDTO.getRemarks());
        }
        
        JobApplication updatedApplication = applicationRepository.save(application);
        return JobApplicationMapper.mapToResponseDTO(updatedApplication);
    }

    @Override
    public PageResponseDTO<ApplicationResponseDTO> getApplicationsByStudent(Long studentId, int pageNo, int pageSize) {
        Pageable pageable = PageRequest.of(pageNo, pageSize);
        Page<JobApplication> page = applicationRepository.findByStudentId(studentId, pageable);
        return mapToPageResponse(page);
    }

    @Override
    public PageResponseDTO<ApplicationResponseDTO> getApplicationsByJob(Long jobId, int pageNo, int pageSize) {
        Pageable pageable = PageRequest.of(pageNo, pageSize);
        Page<JobApplication> page = applicationRepository.findByJobId(jobId, pageable);
        return mapToPageResponse(page);
    }
    
    // Helper method to map Page<JobApplication> to PageResponseDTO
    private PageResponseDTO<ApplicationResponseDTO> mapToPageResponse(Page<JobApplication> page) {
        List<ApplicationResponseDTO> content = page.getContent().stream()
                .map(JobApplicationMapper::mapToResponseDTO)
                .collect(Collectors.toList());
                
        return new PageResponseDTO<>(content, page.getNumber(), page.getSize(), 
                                     page.getTotalElements(), page.getTotalPages(), 
                                     page.isLast());
    }
}
