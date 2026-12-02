package com.cag.datasave.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.TlIfmsExpenditureBillDtl;

@Repository
public interface TlIfmsExpenditureBillDtlRepository
        extends JpaRepository<TlIfmsExpenditureBillDtl, Long> {
	
    @Query("select d.beamsId, d.wfoid from TlIfmsExpenditureBillDtl d "
            + "where d.beamsId is not null group by d.beamsId, d.wfoid")
       List<Object[]> findDistinctBeamsIdAndWfoid();
}
