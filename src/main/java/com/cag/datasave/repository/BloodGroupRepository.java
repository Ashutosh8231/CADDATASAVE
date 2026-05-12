package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.cag.datasave.model.bio.BloodGroupMaster;

public interface BloodGroupRepository extends JpaRepository<BloodGroupMaster,Long>{
	@Query("SELECT COALESCE(MAX(a.id), 0) FROM BloodGroupMaster a")
	Long findMaxId();
}
