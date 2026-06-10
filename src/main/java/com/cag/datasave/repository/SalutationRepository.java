package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.cag.datasave.model.bio.SalutationMaster;

public interface SalutationRepository extends JpaRepository<SalutationMaster,Long>{
	
    @Query("""
            SELECT s.id
            FROM SalutationMaster s
            WHERE UPPER(TRIM(s.salutationName))
                  = UPPER(TRIM(:name))
            """)
    Long findIdBySalutationName(
            @Param("name") String name);
}
