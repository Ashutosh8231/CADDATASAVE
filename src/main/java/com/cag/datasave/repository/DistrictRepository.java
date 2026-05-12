package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.cag.datasave.model.bio.DistrictMaster;

public interface DistrictRepository extends JpaRepository<DistrictMaster,Long>{
	@Query("SELECT COALESCE(MAX(a.id), 0) FROM DistrictMaster a")
	Long findMaxId();
}
