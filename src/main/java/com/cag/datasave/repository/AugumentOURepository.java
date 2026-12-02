package com.cag.datasave.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.AugumentOU;

@Repository
public interface AugumentOURepository extends JpaRepository<AugumentOU, String>{
	
	@Query("""
		       SELECT o
		       FROM AugumentOU o
		       WHERE UPPER(TRIM(o.ouName))
		       =
		       UPPER(TRIM(:ouName))
		       """)
		Optional<AugumentOU> findByOuName(
		        @Param("ouName") String ouName);
	
	
}
