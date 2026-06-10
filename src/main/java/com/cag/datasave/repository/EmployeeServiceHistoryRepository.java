package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.cag.datasave.model.bio.EmployeeServiceHistory;

public interface EmployeeServiceHistoryRepository extends JpaRepository<EmployeeServiceHistory,Long>{
	@Query("SELECT COALESCE(MAX(a.id), 0) FROM EmployeeServiceHistory a")
	Long findMaxId();
	
	  @Query(value =
	            "SELECT SEQ_SESH.NEXTVAL FROM DUAL",
	            nativeQuery = true)
	    Long getNextServiceHistorySequence();
}
