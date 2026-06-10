package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.cag.datasave.model.bio.AugmsDesignation;

public interface AugmsDesignationRepository extends JpaRepository<AugmsDesignation, String>{
    @Query("""
            SELECT a.desigId
            FROM AugmsDesignation a
            WHERE UPPER(TRIM(a.desigName))
                  = UPPER(TRIM(:designationName))
            """)
    String findDesignationIdByName(
            @Param("designationName")
            String designationName);
}
