package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.TtIfmsFundWithdrawal;

@Repository
public interface TtIfmsFundWithdrawalRepository
        extends JpaRepository<TtIfmsFundWithdrawal, String> {

}