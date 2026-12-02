package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.FundRequestDetail;

@Repository
public interface FundRequestDetailRepository
        extends JpaRepository<FundRequestDetail, Long> {
}