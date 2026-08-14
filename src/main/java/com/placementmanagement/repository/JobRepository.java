package com.placementmanagement.repository;

import com.placementmanagement.entity.Job;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {

    // Advanced JPQL query: Allows searching by Job Title OR Role OR Company Name
    @Query("SELECT j FROM Job j JOIN j.company c WHERE " +
           "(:keyword IS NULL OR LOWER(j.jobTitle) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(j.jobRole) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(c.name) LIKE LOWER(CONCAT('%', :keyword, '%'))) AND " +
           "(:companyId IS NULL OR c.id = :companyId) AND " +
           "(:isActive IS NULL OR j.isActive = :isActive)")
    Page<Job> searchJobs(@Param("keyword") String keyword, 
                         @Param("companyId") Long companyId, 
                         @Param("isActive") Boolean isActive, 
                         Pageable pageable);
}
