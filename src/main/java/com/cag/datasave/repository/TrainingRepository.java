package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.TrainingBio;
@Repository
public interface TrainingRepository extends JpaRepository<TrainingBio,Long>{
	@Query("SELECT COALESCE(MAX(a.rowId), 0) FROM TrainingBio a")
	Long findMaxId();
}
