package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.cag.datasave.model.bio.AwardsBio;


@Repository
public interface AwardsRepository extends JpaRepository<AwardsBio, Long>{

	@Query("SELECT COALESCE(MAX(a.id), 0) FROM AwardsBio a")
	Long findMaxId();

}
