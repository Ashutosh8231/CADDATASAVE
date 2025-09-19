package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cag.datasave.model.bio.StateMaster;

public interface StateRepository extends JpaRepository<StateMaster,Long>{

}
