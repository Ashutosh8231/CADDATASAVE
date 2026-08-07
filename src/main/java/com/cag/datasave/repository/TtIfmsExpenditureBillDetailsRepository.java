package com.cag.datasave.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.cag.datasave.model.bio.TtIfmsExpenditureBillDetails;

public interface TtIfmsExpenditureBillDetailsRepository extends JpaRepository<TtIfmsExpenditureBillDetails, String> {
	

	
	
	@Query("SELECT t FROM TtIfmsExpenditureBillDetails t WHERE t.wfoid like '%EXPENDITURENONPFMS%'")
	List<TtIfmsExpenditureBillDetails> findNonPfmsRecords();
	
	@Query("SELECT t FROM TtIfmsExpenditureBillDetails t WHERE t.wfoid like '%REFUNDINTIATIONPROCESS%'")
	List<TtIfmsExpenditureBillDetails> findRefundInitiationRecords();
	
	@Query("SELECT t FROM TtIfmsExpenditureBillDetails t WHERE t.wfoid like '%ESIBILL%'")
	List<TtIfmsExpenditureBillDetails> findESIBillRecords();
	
	@Query("SELECT t FROM TtIfmsExpenditureBillDetails t WHERE t.wfoid like '%REFUNDCHALLAN%'")
	List<TtIfmsExpenditureBillDetails> findRefundPFMSRecords();

	@Query("SELECT t FROM TtIfmsExpenditureBillDetails t WHERE t.wfoid like '%EXPENDITUREPFMS%'")
	List<TtIfmsExpenditureBillDetails> findExpPFMSRecords();
}