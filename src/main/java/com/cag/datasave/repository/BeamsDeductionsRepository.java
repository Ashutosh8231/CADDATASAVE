package com.cag.datasave.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.BeamsDeductions;

@Repository
public interface BeamsDeductionsRepository extends JpaRepository<BeamsDeductions, Integer> {

    List<BeamsDeductions> findByBemsEXPID(Integer bemsEXPID);

    List<BeamsDeductions> findByBemsEXPIDIn(List<Integer> bemsEXPIDs);

}