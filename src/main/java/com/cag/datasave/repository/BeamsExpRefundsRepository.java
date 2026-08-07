package com.cag.datasave.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cag.datasave.model.bio.BeamsExpRefunds;

@Repository
public interface BeamsExpRefundsRepository extends JpaRepository<BeamsExpRefunds, Integer> {

    List<BeamsExpRefunds> findByExpCreatedId(Integer expCreatedId);

    List<BeamsExpRefunds> findByExpCreatedIdIn(List<Integer> expCreatedIds);
}