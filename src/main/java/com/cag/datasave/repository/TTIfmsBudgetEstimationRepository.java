package com.cag.datasave.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.TTIfmsBudgetEstimation;
import com.cag.datasave.model.bio.TtIfmsExpenditureBillDetails;

@Repository
public interface TTIfmsBudgetEstimationRepository extends JpaRepository<TTIfmsBudgetEstimation, String> {
	@Query(value = """
	        SELECT BGT_EST_CONS_REF_NO
	        FROM DEV_EGOV.TT_IFMS_BUDGET_ESTIMATION
	        WHERE BGT_EST_CONS_REF_NO IS NOT NULL
	        ORDER BY WFOID DESC
	        FETCH FIRST 1 ROWS ONLY
	        """, nativeQuery = true)
	String getLastConsolidatedReferenceNo();
	
    @Query(value = "SELECT * FROM TT_IFMS_EXPENDITURE_BILL_DETAILS WHERE WFOID LIKE '%EXPENDITURENONPFMS%'", nativeQuery = true)
    List<TtIfmsExpenditureBillDetails> findNonPfmsRecords();
}