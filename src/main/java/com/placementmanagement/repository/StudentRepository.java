package com.placementmanagement.repository;

import com.placementmanagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * Spring Data JPA Repository for the Student entity.
 * 
 * JpaRepository provides standard CRUD methods (save, findById, findAll, delete, etc.) automatically.
 * It takes two generics: <EntityClass, PrimaryKeyType>
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Derived Query Method: Spring Data JPA will automatically write the SQL query for this!
    // Equivalent SQL: SELECT * FROM students WHERE email = ?
    Optional<Student> findByEmail(String email);

    // Equivalent SQL: SELECT * FROM students WHERE enrollment_number = ?
    Optional<Student> findByEnrollmentNumber(String enrollmentNumber);

    // Search with Pagination and Sorting
    @Query("SELECT s FROM Student s WHERE " +
           "(:course IS NULL OR LOWER(s.course) LIKE LOWER(CONCAT('%', :course, '%'))) AND " +
           "(:branch IS NULL OR LOWER(s.branch) LIKE LOWER(CONCAT('%', :branch, '%'))) AND " +
           "(:isActive IS NULL OR s.isActive = :isActive)")
    Page<Student> searchStudents(@Param("course") String course, 
                                 @Param("branch") String branch, 
                                 @Param("isActive") Boolean isActive, 
                                 Pageable pageable);
}
