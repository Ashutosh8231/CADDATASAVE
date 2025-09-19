package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.ServiceDetailBio;

@Repository
public interface ServiceDetailRepository extends JpaRepository<ServiceDetailBio,Long>{

	@Query("SELECT COALESCE(MAX(a.serviceDetailId), 0) FROM ServiceDetailBio a")
	Long findMaxId();
}
