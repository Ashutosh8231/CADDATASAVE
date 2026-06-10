package com.cag.datasave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.cag.datasave.model.bio.IFMSAllocationDetail;

public interface IFMSAllocationDetailRepository extends JpaRepository<IFMSAllocationDetail, Long>{
    @Query(value =
            "SELECT SEQ_ALLOCATION_DETAIL.NEXTVAL FROM DUAL",
            nativeQuery = true)
    Long getNextAllocationDetailSequence();

}
