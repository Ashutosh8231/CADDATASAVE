package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cag.datasave.model.bio.ReligionMaster;

public interface ReligionRepository  extends JpaRepository<ReligionMaster,Long>{

}
