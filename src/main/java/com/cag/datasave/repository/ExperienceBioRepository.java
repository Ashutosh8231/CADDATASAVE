package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.ExperienceBio;

@Repository
public interface ExperienceBioRepository extends JpaRepository<ExperienceBio,Long>{
	@Query("SELECT COALESCE(MAX(a.experienceId), 0) FROM ExperienceBio a")
	Long findMaxId();
}
