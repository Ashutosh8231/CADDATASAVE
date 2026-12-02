package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.TlIfmsFundWithdrawalDtl;

@Repository
public interface TlIfmsFundWithdrawalDtlRepository
        extends JpaRepository<TlIfmsFundWithdrawalDtl, Long> {

}