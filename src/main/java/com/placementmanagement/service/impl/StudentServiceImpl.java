package com.placementmanagement.service.impl;

import com.placementmanagement.dto.request.StudentRequestDTO;
import com.placementmanagement.dto.response.StudentResponseDTO;
import com.placementmanagement.entity.Student;
import com.placementmanagement.exception.DuplicateResourceException;
import com.placementmanagement.exception.ResourceNotFoundException;
import com.placementmanagement.dto.response.PageResponseDTO;
import com.placementmanagement.entity.Skill;
import com.placementmanagement.repository.SkillRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import com.placementmanagement.mapper.StudentMapper;
import com.placementmanagement.repository.StudentRepository;
import com.placementmanagement.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.HashSet;
import java.util.stream.Collectors;

/**
 * Implementation of the StudentService interface.
 * The @Service annotation tells Spring to manage this class as a bean.
 * This is where our business logic lives!
 */
@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final SkillRepository skillRepository;

    // Constructor injection (Best practice, better than @Autowired field injection)
    public StudentServiceImpl(StudentRepository studentRepository, SkillRepository skillRepository) {
        this.studentRepository = studentRepository;
        this.skillRepository = skillRepository;
    }

    @Override
    public StudentResponseDTO addStudent(StudentRequestDTO requestDTO) {
        // Business Rule: Check if email already exists
        Optional<Student> existingEmail = studentRepository.findByEmail(requestDTO.getEmail());
        if (existingEmail.isPresent()) {
            throw new DuplicateResourceException("Student with email " + requestDTO.getEmail() + " already exists.");
        }

        // 1. Convert DTO to Entity
        Student studentEntity = StudentMapper.mapToEntity(requestDTO);
        
        // Handle Skills
        if (requestDTO.getSkills() != null && !requestDTO.getSkills().isEmpty()) {
            Set<Skill> skills = getOrCreateSkills(requestDTO.getSkills());
            studentEntity.setSkills(skills);
        }
        
        // 2. Save Entity to Database
        Student savedStudent = studentRepository.save(studentEntity);
        
        // 3. Convert saved Entity back to Response DTO
        return StudentMapper.mapToResponseDTO(savedStudent);
    }

    @Override
    public List<StudentResponseDTO> getAllStudents() {
        // Fetch all students, then use Java Streams to convert the list of Entities to a list of Response DTOs
        List<Student> students = studentRepository.findAll();
        
        return students.stream()
                .map(StudentMapper::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public StudentResponseDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
                
        return StudentMapper.mapToResponseDTO(student);
    }

    @Override
    public StudentResponseDTO updateStudent(Long id, StudentRequestDTO requestDTO) {
        // First check if the student exists
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
                
        // Update the fields (You could also use a mapper method for this)
        existingStudent.setFirstName(requestDTO.getFirstName());
        existingStudent.setLastName(requestDTO.getLastName());
        existingStudent.setCourse(requestDTO.getCourse());
        existingStudent.setBranch(requestDTO.getBranch());
        existingStudent.setCgpa(requestDTO.getCgpa());
        existingStudent.setGraduationYear(requestDTO.getGraduationYear());
        
        if (requestDTO.getActiveBacklogs() != null) {
            existingStudent.setActiveBacklogs(requestDTO.getActiveBacklogs());
        }
        
        // Update Skills
        if (requestDTO.getSkills() != null) {
            Set<Skill> skills = getOrCreateSkills(requestDTO.getSkills());
            existingStudent.setSkills(skills);
        }
        
        // Save the updated entity
        Student updatedStudent = studentRepository.save(existingStudent);
        
        return StudentMapper.mapToResponseDTO(updatedStudent);
    }

    @Override
    public void deactivateStudent(Long id) {
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
                
        existingStudent.setIsActive(false);
        studentRepository.save(existingStudent);
    }

    @Override
    public PageResponseDTO<StudentResponseDTO> searchStudents(String course, String branch, Boolean isActive, 
                                                              int pageNo, int pageSize, String sortBy, String sortDir) {
        
        // 1. Create Sort object based on direction
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();
                
        // 2. Create Pageable instance
        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
        
        // 3. Fetch paginated results from repository
        Page<Student> studentsPage = studentRepository.searchStudents(course, branch, isActive, pageable);
        
        // 4. Map Entities to DTOs
        List<StudentResponseDTO> content = studentsPage.getContent().stream()
                .map(StudentMapper::mapToResponseDTO)
                .collect(Collectors.toList());
                
        // 5. Build and return custom PageResponseDTO
        PageResponseDTO<StudentResponseDTO> pageResponse = new PageResponseDTO<>();
        pageResponse.setContent(content);
        pageResponse.setPageNo(studentsPage.getNumber());
        pageResponse.setPageSize(studentsPage.getSize());
        pageResponse.setTotalElements(studentsPage.getTotalElements());
        pageResponse.setTotalPages(studentsPage.getTotalPages());
        pageResponse.setLast(studentsPage.isLast());
        
        return pageResponse;
    }

    private Set<Skill> getOrCreateSkills(Set<String> skillNames) {
        Set<Skill> skills = new HashSet<>();
        for (String skillName : skillNames) {
            String trimmedName = skillName.trim();
            if (trimmedName.isEmpty()) continue;
            
            Skill skill = skillRepository.findByNameIgnoreCase(trimmedName)
                    .orElseGet(() -> skillRepository.save(new Skill(trimmedName)));
            skills.add(skill);
        }
        return skills;
    }
}
