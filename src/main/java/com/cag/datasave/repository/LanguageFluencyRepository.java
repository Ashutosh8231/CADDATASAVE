package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cag.datasave.model.bio.LanguageFluencyMaster;

public interface LanguageFluencyRepository  extends JpaRepository<LanguageFluencyMaster,Long>{

}
