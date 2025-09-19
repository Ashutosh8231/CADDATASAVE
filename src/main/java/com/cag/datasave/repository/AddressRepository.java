package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.cag.datasave.model.bio.EmployeeAddressBio;

@Repository
public interface AddressRepository extends JpaRepository<EmployeeAddressBio, Long>{
	
	@Query("SELECT COALESCE(MAX(a.id), 0) FROM EmployeeAddressBio a")
	Long findMaxId();
}
