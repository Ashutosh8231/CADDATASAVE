package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.SexMaster;

@Repository
public interface SexMasterRepository extends JpaRepository<SexMaster, Long> {
    @Query("SELECT s.sexId FROM SexMaster s WHERE LOWER(s.sexName) = LOWER(:sexName)")
    Long findIdByName(@Param("name") String sexName);
}