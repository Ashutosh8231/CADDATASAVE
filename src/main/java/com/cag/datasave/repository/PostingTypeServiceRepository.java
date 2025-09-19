package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cag.datasave.model.bio.PostingTypeServiceMaster;

public interface PostingTypeServiceRepository extends JpaRepository<PostingTypeServiceMaster, Long>{

}
