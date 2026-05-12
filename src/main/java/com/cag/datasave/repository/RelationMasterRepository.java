package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.RelationMaster;

@Repository
public interface RelationMasterRepository extends JpaRepository<RelationMaster, Long> {

    @Query("SELECT r.relationId FROM RelationMaster r WHERE LOWER(r.relationName) = LOWER(:name)")
    Long findIdByRelationName(@Param("name") String name);
}