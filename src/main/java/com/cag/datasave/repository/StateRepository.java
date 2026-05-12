package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.cag.datasave.model.bio.StateMaster;

public interface StateRepository extends JpaRepository<StateMaster,Long>{
	@Query("SELECT COALESCE(MAX(a.id), 0) FROM StateMaster a")
	Long findMaxId();
}
