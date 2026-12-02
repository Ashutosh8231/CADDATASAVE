package com.cag.datasave.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.BeamsBudgetAdditional;

@Repository
public interface BeamsBudgetAdditionalRepository
        extends JpaRepository<BeamsBudgetAdditional, Long> {
	
    List<BeamsBudgetAdditional> findByAllocationType(String allocationType);
}