package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.TourTempWorkflow;

@Repository
public interface TourTempWorkflowRepository 
        extends JpaRepository<TourTempWorkflow, Long> {

    // Optional: check duplicate before insert
    boolean existsByOuIdAndEmployeeEmail(Long ouId, String employeeEmail);

}