package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cag.datasave.model.bio.HrmsCategory;

public interface HrmsCategoryRepository extends JpaRepository<HrmsCategory, String>{

}
