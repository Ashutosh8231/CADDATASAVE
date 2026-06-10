package com.cag.datasave.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.BeamsBudgetAllocationMaster;
import com.cag.datasave.model.bio.BeamsBudgetAllocationPK;

@Repository
public interface BeamsBudgetAllocationMasterRepository
        extends JpaRepository<
                BeamsBudgetAllocationMaster,
                BeamsBudgetAllocationPK> {

    List<BeamsBudgetAllocationMaster>
    findByFinyear(String finyear);

}