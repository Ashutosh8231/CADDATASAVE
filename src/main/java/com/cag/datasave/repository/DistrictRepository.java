package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cag.datasave.model.bio.DistrictMaster;

public interface DistrictRepository extends JpaRepository<DistrictMaster,Long>{

}
