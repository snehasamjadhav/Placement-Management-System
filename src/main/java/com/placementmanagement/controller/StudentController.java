package com.placementmanagement.controller;

import com.placementmanagement.dto.request.StudentRequestDTO;
import com.placementmanagement.dto.response.StudentResponseDTO;
import com.placementmanagement.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.placementmanagement.dto.response.PageResponseDTO;

import java.util.List;

/**
 * REST Controller for Student operations.
 * This class exposes HTTP endpoints that clients (like Postman or a frontend) can call.
 */
@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    // Constructor Injection
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    /**
     * POST /api/students
     * Creates a new student.
     */
    @PostMapping
    public ResponseEntity<StudentResponseDTO> addStudent(@Valid @RequestBody StudentRequestDTO requestDTO) {
        StudentResponseDTO responseDTO = studentService.addStudent(requestDTO);
        // Return 201 Created status code along with the created data
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    /**
     * GET /api/students
     * Retrieves all students.
     */
    @GetMapping
    public ResponseEntity<List<StudentResponseDTO>> getAllStudents() {
        List<StudentResponseDTO> students = studentService.getAllStudents();
        return new ResponseEntity<>(students, HttpStatus.OK);
    }

    /**
     * GET /api/students/{id}
     * Retrieves a single student by their ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> getStudentById(@PathVariable Long id) {
        StudentResponseDTO responseDTO = studentService.getStudentById(id);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    /**
     * PUT /api/students/{id}
     * Updates an existing student.
     */
    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> updateStudent(
            @PathVariable Long id, 
            @Valid @RequestBody StudentRequestDTO requestDTO) {
        
        StudentResponseDTO responseDTO = studentService.updateStudent(id, requestDTO);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    /**
     * GET /api/students/search
     * Searches students with pagination and sorting.
     */
    @GetMapping("/search")
    public ResponseEntity<PageResponseDTO<StudentResponseDTO>> searchStudents(
            @RequestParam(value = "course", required = false) String course,
            @RequestParam(value = "branch", required = false) String branch,
            @RequestParam(value = "isActive", required = false) Boolean isActive,
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "id", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir
    ) {
        PageResponseDTO<StudentResponseDTO> response = studentService.searchStudents(
                course, branch, isActive, pageNo, pageSize, sortBy, sortDir);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    /**
     * DELETE /api/students/{id}
     * Deactivates a student (Soft delete).
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deactivateStudent(@PathVariable Long id) {
        studentService.deactivateStudent(id);
        return new ResponseEntity<>("Student deactivated successfully.", HttpStatus.OK);
    }
}
