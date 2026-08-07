package com.cag.datasave.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.BeamsSanctions;

@Repository
public interface BeamsSanctionsRepository extends JpaRepository<BeamsSanctions, Integer> {

    List<BeamsSanctions> findByBemsEXPID(Integer bemsEXPID);

    List<BeamsSanctions> findByBemsEXPIDIn(List<Integer> bemsEXPIDs);

}