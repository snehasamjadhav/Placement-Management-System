package com.placementmanagement.service;

import com.placementmanagement.dto.request.StudentRequestDTO;
import com.placementmanagement.dto.response.StudentResponseDTO;
import com.placementmanagement.dto.response.PageResponseDTO;

import java.util.List;

/**
 * Service Interface for Student operations.
 * This defines the "contract" of what the service can do, without showing how it does it.
 */
public interface StudentService {
    
    StudentResponseDTO addStudent(StudentRequestDTO requestDTO);
    
    List<StudentResponseDTO> getAllStudents();
    
    StudentResponseDTO getStudentById(Long id);
    
    StudentResponseDTO updateStudent(Long id, StudentRequestDTO requestDTO);
    
    void deactivateStudent(Long id);
    
    PageResponseDTO<StudentResponseDTO> searchStudents(String course, String branch, Boolean isActive, 
                                                       int pageNo, int pageSize, String sortBy, String sortDir);
}
