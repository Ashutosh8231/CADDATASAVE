package com.cag.datasave.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.BeamsDdoList;

@Repository
public interface BeamsDdoListRepository
        extends JpaRepository<BeamsDdoList, String> {
    Optional<BeamsDdoList> findByDdoCd(String ddoCd);

}