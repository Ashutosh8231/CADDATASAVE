package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.ClaimMedicalHospital;

@Repository
public interface ClaimMedicalHospitalRepository extends JpaRepository<ClaimMedicalHospital, Long>{
	@Query(value = """
	        SELECT 
	            CASE 
	                WHEN NVL(MAX(HOSPITAL_ID), 0) < 2615 THEN 2615
	                ELSE NVL(MAX(HOSPITAL_ID), 0) + 1
	            END AS NEXT_HOSPITAL_ID
	        FROM DEV_EGOV_DATA.TM_CLAIM_MEDICAL_HOSPITAL
	        """, nativeQuery = true)
	Long findNextHospitalId();
}
