package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.TrainingBio;
@Repository
public interface TrainingRepository extends JpaRepository<TrainingBio,String>{
	@Query(
			  value = "SELECT COALESCE(MAX(TO_NUMBER(trn_rowid)), 0) " +
			          "FROM dev_egov.TT_HRMS_TRAINING_MISSING " +
			          "WHERE REGEXP_LIKE(trn_rowid, '^[0-9]+$')",
			  nativeQuery = true
			)
			Long findMaxId();

}
