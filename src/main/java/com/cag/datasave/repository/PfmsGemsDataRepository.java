package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.PfmsGemsData;

@Repository
public interface PfmsGemsDataRepository extends JpaRepository<PfmsGemsData, Integer> {

}