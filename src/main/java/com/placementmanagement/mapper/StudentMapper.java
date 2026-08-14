package com.placementmanagement.mapper;

import com.placementmanagement.dto.request.StudentRequestDTO;
import com.placementmanagement.dto.response.StudentResponseDTO;
import com.placementmanagement.entity.Student;
import com.placementmanagement.entity.Skill;

import java.util.stream.Collectors;

public class StudentMapper {

    public static Student mapToEntity(StudentRequestDTO requestDTO) {
        if (requestDTO == null) return null;
        
        Student student = new Student();
        student.setFirstName(requestDTO.getFirstName());
        student.setLastName(requestDTO.getLastName());
        student.setEmail(requestDTO.getEmail());
        student.setEnrollmentNumber(requestDTO.getEnrollmentNumber());
        student.setCourse(requestDTO.getCourse());
        student.setBranch(requestDTO.getBranch());
        student.setGraduationYear(requestDTO.getGraduationYear());
        student.setCgpa(requestDTO.getCgpa());
        student.setActiveBacklogs(requestDTO.getActiveBacklogs() != null ? requestDTO.getActiveBacklogs() : 0);
        return student;
    }

    public static StudentResponseDTO mapToResponseDTO(Student student) {
        if (student == null) return null;
        
        StudentResponseDTO responseDTO = new StudentResponseDTO();
        responseDTO.setId(student.getId());
        responseDTO.setFirstName(student.getFirstName());
        responseDTO.setLastName(student.getLastName());
        responseDTO.setEmail(student.getEmail());
        responseDTO.setEnrollmentNumber(student.getEnrollmentNumber());
        responseDTO.setCourse(student.getCourse());
        responseDTO.setBranch(student.getBranch());
        responseDTO.setGraduationYear(student.getGraduationYear());
        responseDTO.setCgpa(student.getCgpa());
        responseDTO.setActiveBacklogs(student.getActiveBacklogs());
        responseDTO.setIsActive(student.getIsActive());
        responseDTO.setCreatedAt(student.getCreatedAt());

        if (student.getSkills() != null) {
            responseDTO.setSkills(student.getSkills().stream().map(Skill::getName).collect(Collectors.toSet()));
        }
        
        return responseDTO;
    }
}
