package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.cag.datasave.model.bio.FinancialYearIFMS;

public interface FinancialYearIFMSRepository extends JpaRepository<FinancialYearIFMS, Long>{
	@Query("""
	        select f
	        from FinancialYearIFMS f
	        where f.finCode = :finCode
	        """)
	FinancialYearIFMS findByYear(@Param("finCode") String finCode);
}
