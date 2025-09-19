package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cag.datasave.model.bio.PassingYearMaster;

public interface PassingYearRepository  extends JpaRepository<PassingYearMaster,Long>{

}
