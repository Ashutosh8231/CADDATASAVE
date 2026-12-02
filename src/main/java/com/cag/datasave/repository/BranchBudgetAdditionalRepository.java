package com.cag.datasave.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.BranchBudgetAdditional;

@Repository
public interface BranchBudgetAdditionalRepository
extends JpaRepository<BranchBudgetAdditional, Long> {
    List<BranchBudgetAdditional> findByAllocationType(String allocationType);

}