package com.placementmanagement.controller;

import com.placementmanagement.dto.request.ApplicationRequestDTO;
import com.placementmanagement.dto.request.ApplicationStatusUpdateDTO;
import com.placementmanagement.dto.response.ApplicationResponseDTO;
import com.placementmanagement.dto.response.PageResponseDTO;
import com.placementmanagement.service.JobApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/applications")
public class JobApplicationController {

    private final JobApplicationService applicationService;

    public JobApplicationController(JobApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PostMapping
    public ResponseEntity<ApplicationResponseDTO> applyForJob(@Valid @RequestBody ApplicationRequestDTO requestDTO) {
        ApplicationResponseDTO responseDTO = applicationService.applyForJob(requestDTO);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<ApplicationResponseDTO> updateApplicationStatus(
            @PathVariable Long id,
            @Valid @RequestBody ApplicationStatusUpdateDTO statusUpdateDTO) {
        ApplicationResponseDTO responseDTO = applicationService.updateStatus(id, statusUpdateDTO);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<PageResponseDTO<ApplicationResponseDTO>> getApplicationsByStudent(
            @PathVariable Long studentId,
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize) {
        
        PageResponseDTO<ApplicationResponseDTO> response = applicationService.getApplicationsByStudent(studentId, pageNo, pageSize);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/job/{jobId}")
    public ResponseEntity<PageResponseDTO<ApplicationResponseDTO>> getApplicationsByJob(
            @PathVariable Long jobId,
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize) {
        
        PageResponseDTO<ApplicationResponseDTO> response = applicationService.getApplicationsByJob(jobId, pageNo, pageSize);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
