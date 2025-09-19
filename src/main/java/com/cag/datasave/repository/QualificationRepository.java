package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.EmpTechQualificationBio;
import com.cag.datasave.model.bio.QualificationBio;

@Repository
public interface QualificationRepository extends JpaRepository<EmpTechQualificationBio, Long>{

	@Query("SELECT COALESCE(MAX(a.id), 0) FROM EmpTechQualificationBio a")
	Long findMaxId();

}
