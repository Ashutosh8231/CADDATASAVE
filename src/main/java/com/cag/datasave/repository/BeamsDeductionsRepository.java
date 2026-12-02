package com.cag.datasave.repository;

import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.BeamsDeductions;

@Repository
public interface BeamsDeductionsRepository extends JpaRepository<BeamsDeductions, Integer> {

    List<BeamsDeductions> findByBemsEXPID(Integer bemsEXPID);

    List<BeamsDeductions> findByBemsEXPIDIn(List<Integer> bemsEXPIDs);

    @Query(value = "SELECT bd.* FROM DEV_EGOV_DATA.BEAMS_DEDUCTIONS_2627 bd WHERE bd.PFMSUNIQCODE = :pfmsUniqCode AND bd.BEMSEXPID = :bemsExpId", nativeQuery = true)
    List<BeamsDeductions> findByPfmsUniqcodeAndBemsExpId(@Param("pfmsUniqCode") String pfmsUniqCode, @Param("bemsExpId") Integer bemsExpId);

    // NEW: batch-fetch all deductions matching a set of PFMS unique codes in one query
    @Query(value = "SELECT bd.* FROM DEV_EGOV_DATA.BEAMS_DEDUCTIONS_2627 bd WHERE bd.PFMSUNIQCODE IN :pfmsUniqCodes", nativeQuery = true)
    List<BeamsDeductions> findByPfmsUniqcodeIn(@Param("pfmsUniqCodes") Collection<String> pfmsUniqCodes);

}