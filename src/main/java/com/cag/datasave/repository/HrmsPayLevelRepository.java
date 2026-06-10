package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.cag.datasave.model.bio.HrmsPayLevel;

public interface HrmsPayLevelRepository extends JpaRepository<HrmsPayLevel,Long>{
    @Query("""
            SELECT h.paylId
            FROM HrmsPayLevel h
            WHERE TRIM(h.paylName)
                  = TRIM(:payLevelName)
            """)
    Long findPayLevelIdByName(
            @Param("payLevelName")
            String payLevelName);
}
