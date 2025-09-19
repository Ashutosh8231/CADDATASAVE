package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cag.datasave.model.bio.BloodGroupMaster;

public interface BloodGroupRepository extends JpaRepository<BloodGroupMaster,Long>{

}
