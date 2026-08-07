package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.cag.datasave.model.bio.AugmsDesignation;

public interface AugmsDesignationRepository extends JpaRepository<AugmsDesignation, String>{
	@Query(value = """
	        SELECT desigid
	        FROM augment_data.augms_designation
	        WHERE UPPER(TRIM(designame))
	              = UPPER(TRIM(:designationName))
	        FETCH FIRST 1 ROW ONLY
	        """,
	        nativeQuery = true)
	String findDesignationIdByName(
	        @Param("designationName")
	        String designationName);
    
//    @Query("""
//    	       SELECT a.desigId
//    	       FROM AugmsDesignation a
//    	       WHERE UPPER(TRIM(a.desigName))
//    	             = UPPER(TRIM(:designationName))
//    	       """)
//    	String findDesignationIdByName(String designationName);
}
