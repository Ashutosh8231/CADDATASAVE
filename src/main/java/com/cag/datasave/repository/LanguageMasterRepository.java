package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.cag.datasave.model.bio.LanguageMaster;

public interface LanguageMasterRepository extends JpaRepository<LanguageMaster, Long>{
	 @Query("SELECT h.langId FROM LanguageMaster h WHERE h.langName = :langName")
	 Long findLangIdByLangName(String langName);
}
