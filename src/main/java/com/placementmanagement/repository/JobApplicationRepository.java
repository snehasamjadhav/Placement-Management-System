package com.placementmanagement.repository;

import com.placementmanagement.entity.JobApplication;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
    
    // Checks if the student has already applied for this job
    boolean existsByStudentIdAndJobId(Long studentId, Long jobId);
    
    // Finds all applications made by a specific student
    Page<JobApplication> findByStudentId(Long studentId, Pageable pageable);
    
    // Finds all applications for a specific job
    Page<JobApplication> findByJobId(Long jobId, Pageable pageable);
}
