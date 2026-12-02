package com.cag.datasave.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.AugrlUserUsergroupIfms;

@Repository
public interface AugrlUserUsergroupIfmsRepository
        extends JpaRepository<AugrlUserUsergroupIfms, String> {
    List<AugrlUserUsergroupIfms> findByUserGroupId(String userGroupId);

}