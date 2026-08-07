package com.cag.datasave.repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.cag.datasave.model.bio.EmployeeBio;

import jakarta.transaction.Transactional;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeBio,String>{
	@Query(value = """
		    SELECT 
		        CASE 
		            WHEN NVL(MAX(TO_NUMBER(EMPLOYEEID)), 0) < 9999 THEN 10000
		            ELSE NVL(MAX(TO_NUMBER(EMPLOYEEID)), 0) + 1
		        END AS NEXT_EMP_ID
		    FROM AUGMENT_DATA.AUGMS_EMPLOYEE_940
		    WHERE REGEXP_LIKE(EMPLOYEEID, '^[0-9]+$')
		    """, nativeQuery = true)
		Long findNextEmployeeId();
	
	
    @Query(value =
            "SELECT SEQEMP.NEXTVAL FROM DUAL",
            nativeQuery = true)
    Long getNextEmployeeSequence();

	
  //  Optional<EmployeeBio> findByEmpCode(String empCode);

    List<EmployeeBio> findByEmpCode(String empCode);

//    @Query("SELECT e.employeeId FROM EmployeeBio e WHERE e.empCode = :empCode")
//    String findEmployeeIdByEmpCode(@Param("empCode") String empCode);
	
    @Query("SELECT e.employeeId FROM EmployeeBio e WHERE e.empCode = :empCode ORDER BY e.employeeId")
    List<String> findEmployeeIdByEmpCode(@Param("empCode") String empCode);
    

    

}
