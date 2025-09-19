package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.cag.datasave.model.bio.EmployeeBio;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeBio,String>{
	
	@Query(value = "SELECT NVL(MAX(TO_NUMBER(EMPLOYEEID)), 0) + 1 " +
            "FROM AUGMENT_DATA.AUGMS_EMPLOYEE " +
            "WHERE REGEXP_LIKE(EMPLOYEEID, '^[0-9]+$')",
    nativeQuery = true)
Long findNextEmployeeId();


	
}
