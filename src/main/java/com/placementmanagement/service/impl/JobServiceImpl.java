package com.placementmanagement.service.impl;

import com.placementmanagement.dto.request.JobRequestDTO;
import com.placementmanagement.dto.response.JobResponseDTO;
import com.placementmanagement.dto.response.PageResponseDTO;
import com.placementmanagement.entity.Company;
import com.placementmanagement.entity.Job;
import com.placementmanagement.exception.ResourceNotFoundException;
import com.placementmanagement.mapper.JobMapper;
import com.placementmanagement.repository.CompanyRepository;
import com.placementmanagement.repository.JobRepository;
import com.placementmanagement.service.JobService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;
    private final CompanyRepository companyRepository;

    // Inject BOTH repositories because a Job needs a Company to exist
    public JobServiceImpl(JobRepository jobRepository, CompanyRepository companyRepository) {
        this.jobRepository = jobRepository;
        this.companyRepository = companyRepository;
    }

    @Override
    public JobResponseDTO addJob(JobRequestDTO requestDTO) {
        // 1. Verify that the company exists in the database
        Company company = companyRepository.findById(requestDTO.getCompanyId())
                .orElseThrow(() -> new ResourceNotFoundException("Company not found with id: " + requestDTO.getCompanyId()));

        // 2. Map DTO to Job Entity
        Job job = JobMapper.mapToEntity(requestDTO);
        
        // 3. Set the relationship!
        job.setCompany(company);
        
        // 4. Save and return
        Job savedJob = jobRepository.save(job);
        return JobMapper.mapToResponseDTO(savedJob);
    }

    @Override
    public JobResponseDTO getJobById(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + id));
        return JobMapper.mapToResponseDTO(job);
    }

    @Override
    public JobResponseDTO updateJob(Long id, JobRequestDTO requestDTO) {
        Job existingJob = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + id));

        // If the companyId is changed, verify the new company exists
        if (!existingJob.getCompany().getId().equals(requestDTO.getCompanyId())) {
            Company newCompany = companyRepository.findById(requestDTO.getCompanyId())
                    .orElseThrow(() -> new ResourceNotFoundException("Company not found with id: " + requestDTO.getCompanyId()));
            existingJob.setCompany(newCompany);
        }

        // Update fields
        existingJob.setJobTitle(requestDTO.getJobTitle());
        existingJob.setJobRole(requestDTO.getJobRole());
        existingJob.setDescription(requestDTO.getDescription());
        existingJob.setRequiredSkills(requestDTO.getRequiredSkills());
        existingJob.setMinCgpa(requestDTO.getMinCgpa());
        existingJob.setMaxBacklogs(requestDTO.getMaxBacklogs());
        existingJob.setSalaryPackage(requestDTO.getSalaryPackage());
        existingJob.setApplicationDeadline(requestDTO.getApplicationDeadline());

        Job updatedJob = jobRepository.save(existingJob);
        return JobMapper.mapToResponseDTO(updatedJob);
    }

    @Override
    public void deactivateJob(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + id));
        job.setIsActive(false);
        jobRepository.save(job);
    }

    @Override
    public PageResponseDTO<JobResponseDTO> searchJobs(String keyword, Long companyId, Boolean isActive, 
                                                      int pageNo, int pageSize, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();
        
        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
        Page<Job> jobsPage = jobRepository.searchJobs(keyword, companyId, isActive, pageable);
        
        List<JobResponseDTO> content = jobsPage.getContent().stream()
                .map(JobMapper::mapToResponseDTO)
                .collect(Collectors.toList());
                
        return new PageResponseDTO<>(content, jobsPage.getNumber(), jobsPage.getSize(), 
                                     jobsPage.getTotalElements(), jobsPage.getTotalPages(), 
                                     jobsPage.isLast());
    }
}
