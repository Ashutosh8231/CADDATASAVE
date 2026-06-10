package com.cag.datasave.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.BeamsBudgetAllocationId;
import com.cag.datasave.model.bio.BeamsBudgetAllocationMaster;

@Repository
public interface BeamsBudgetAllocationRepository
        extends JpaRepository<
                BeamsBudgetAllocationMaster,
                BeamsBudgetAllocationId> {

    List<BeamsBudgetAllocationMaster>
    findByFinyear(String finyear);

}