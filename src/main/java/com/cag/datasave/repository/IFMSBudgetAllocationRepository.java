package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.cag.datasave.model.bio.IFMSBudgetAllocation;

public interface IFMSBudgetAllocationRepository extends JpaRepository<IFMSBudgetAllocation, String>{
    @Query(value =
            "SELECT SEQ_BUDGET_ALLOC.NEXTVAL FROM DUAL",
            nativeQuery = true)
    Long getNextBudgetAllocationSequence();
}
