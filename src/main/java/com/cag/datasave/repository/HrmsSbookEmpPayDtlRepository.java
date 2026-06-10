package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.cag.datasave.model.bio.HrmsSbookEmpPayDtl;

public interface HrmsSbookEmpPayDtlRepository extends JpaRepository<HrmsSbookEmpPayDtl, Long>{
    @Query("""
            SELECT COALESCE(MAX(h.id), 0) + 1
            FROM HrmsSbookEmpPayDtl h
            """)
    Long getNextSepdId();
}
