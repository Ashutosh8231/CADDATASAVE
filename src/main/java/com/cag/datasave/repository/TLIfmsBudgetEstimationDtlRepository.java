package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.TLIfmsBudgetEstimationDtl;

@Repository
public interface TLIfmsBudgetEstimationDtlRepository extends JpaRepository<TLIfmsBudgetEstimationDtl, Long> {

}