package com.placementmanagement.dto.response;

import com.placementmanagement.enums.ApplicationStatus;
import java.time.LocalDateTime;

public class ApplicationResponseDTO {

    private Long id;
    private StudentResponseDTO student;
    private JobResponseDTO job;
    private ApplicationStatus status;
    private LocalDateTime appliedAt;
    private String remarks;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public StudentResponseDTO getStudent() { return student; }
    public void setStudent(StudentResponseDTO student) { this.student = student; }

    public JobResponseDTO getJob() { return job; }
    public void setJob(JobResponseDTO job) { this.job = job; }

    public ApplicationStatus getStatus() { return status; }
    public void setStatus(ApplicationStatus status) { this.status = status; }

    public LocalDateTime getAppliedAt() { return appliedAt; }
    public void setAppliedAt(LocalDateTime appliedAt) { this.appliedAt = appliedAt; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
}
