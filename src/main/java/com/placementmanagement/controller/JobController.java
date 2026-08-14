package com.placementmanagement.controller;

import com.placementmanagement.dto.request.JobRequestDTO;
import com.placementmanagement.dto.response.JobResponseDTO;
import com.placementmanagement.dto.response.PageResponseDTO;
import com.placementmanagement.service.JobService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @PostMapping
    public ResponseEntity<JobResponseDTO> addJob(@Valid @RequestBody JobRequestDTO requestDTO) {
        JobResponseDTO responseDTO = jobService.addJob(requestDTO);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobResponseDTO> getJobById(@PathVariable Long id) {
        JobResponseDTO responseDTO = jobService.getJobById(id);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @GetMapping("/search")
    public ResponseEntity<PageResponseDTO<JobResponseDTO>> searchJobs(
            @RequestParam(value = "keyword", required = false) String keyword,
            @RequestParam(value = "companyId", required = false) Long companyId,
            @RequestParam(value = "isActive", required = false) Boolean isActive,
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "id", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir
    ) {
        PageResponseDTO<JobResponseDTO> response = jobService.searchJobs(
                keyword, companyId, isActive, pageNo, pageSize, sortBy, sortDir);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobResponseDTO> updateJob(
            @PathVariable Long id, 
            @Valid @RequestBody JobRequestDTO requestDTO) {
        JobResponseDTO responseDTO = jobService.updateJob(id, requestDTO);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deactivateJob(@PathVariable Long id) {
        jobService.deactivateJob(id);
        return new ResponseEntity<>("Job deactivated successfully.", HttpStatus.OK);
    }
}
