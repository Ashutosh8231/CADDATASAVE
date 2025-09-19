package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cag.datasave.model.bio.SalutationMaster;

public interface SalutationRepository extends JpaRepository<SalutationMaster,Long>{

}
