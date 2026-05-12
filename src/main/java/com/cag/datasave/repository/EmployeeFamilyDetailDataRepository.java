package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.cag.datasave.model.bio.EmployeeFamilyDetailData;

public interface EmployeeFamilyDetailDataRepository extends JpaRepository<EmployeeFamilyDetailData,Long>{
	@Query("SELECT COALESCE(MAX(a.id), 0) FROM EmployeeFamilyDetailData a")
	Long findMaxId();
}
