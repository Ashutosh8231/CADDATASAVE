package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.cag.datasave.model.bio.MaritalStatusMaster;

public interface MaritalStatusRepository extends JpaRepository<MaritalStatusMaster,Long>{
    @Query("SELECT m.maritalStatusId FROM MaritalStatusMaster m WHERE LOWER(m.maritalStatusName) = LOWER(:name)")
    Long findIdByName(@Param("name") String name);
}