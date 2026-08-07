package com.cag.datasave.repository;

import java.math.BigDecimal;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cag.datasave.model.bio.TlIfmsExpenditureDeduction;

public interface TlIfmsExpenditureDeductionRepository extends JpaRepository<TlIfmsExpenditureDeduction, BigDecimal> {

}
