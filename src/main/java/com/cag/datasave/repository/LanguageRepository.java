package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.cag.datasave.model.bio.LanguageBio;

@Repository
public interface LanguageRepository extends JpaRepository<LanguageBio, Long>{
	@Query("SELECT COALESCE(MAX(a.langId), 0) FROM LanguageBio a")
	Long findMaxId();
}
