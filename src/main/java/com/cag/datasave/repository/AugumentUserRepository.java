package com.cag.datasave.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cag.datasave.model.bio.AugumentUser;

public interface AugumentUserRepository extends JpaRepository<AugumentUser,String>{
	    Optional<AugumentUser> findByUserId(String userId);
}
