package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.cag.datasave.model.bio.EmployeeIdentification;

public interface EmployeeIdentificationRepository extends JpaRepository<EmployeeIdentification,Long>{
	@Query("SELECT COALESCE(MAX(a.id), 0) FROM EmployeeIdentification a")
	Long findMaxId();
}
